#!/usr/bin/env bash
#
# Licensed to the Apache Software Foundation (ASF) under one
# or more contributor license agreements.  See the NOTICE file
# distributed with this work for additional information
# regarding copyright ownership.  The ASF licenses this file
# to you under the Apache License, Version 2.0 (the
# "License"); you may not use this file except in compliance
# with the License.  You may obtain a copy of the License at
#
#   http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing,
# software distributed under the License is distributed on an
# "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
# KIND, either express or implied.  See the License for the
# specific language governing permissions and limitations
# under the License.
#
set -euo pipefail

usage() {
    cat <<'USAGE'
Run the NullAway null checker over the NetBeans sources.

Usage: nbbuild/nullaway/run-nullaway.sh [options]

  (no options)       build NullAway, then check the whole IDE (the "release" clusters)
  -c, --config NAME  check a smaller cluster config: platform, java, basic, ... (or "full")
  -s, --setup-only   build NullAway and resolve its dependencies, but do not check anything
  -h, --help         show this help

Environment:
  NULLAWAY_DIR       NullAway checkout          (default: "NullAway" next to this repository)
  NULLAWAY_JDK       JDK home, 21.0.8 or later  (default: an installed JDK 21)
  NULLAWAY_PACKAGES  packages to check          (default: org.netbeans,org.openide,org.openidex)
  NULLAWAY_OPTS      extra Error Prone flags, e.g. "-XepOpt:NullAway:JSpecifyMode=true"
  NULLAWAY_HEAP      heap for the build         (default: 3g)
  NULLAWAY_WARNINGS  absolute path of the report (default: nullaway-warnings.txt in the repository root)

The report holds only NullAway's warnings. The check builds a fresh copy of the
working tree, uncommitted changes included, under nbbuild/build/nullaway, so it
does not disturb a normal build.
USAGE
}

die() { echo "error: $*" >&2; exit 1; }
step() { echo; echo "==> $*"; }

ROOT=$(cd "$(dirname "${BASH_SOURCE[0]}")/../.." && pwd -P)
NULLAWAY_DIR=${NULLAWAY_DIR:-$(dirname "$ROOT")/NullAway}
PACKAGES=${NULLAWAY_PACKAGES:-org.netbeans,org.openide,org.openidex}
OUT=$ROOT/nbbuild/build/nullaway
SRC=$OUT/src
WARNINGS=${NULLAWAY_WARNINGS:-$ROOT/nullaway-warnings.txt}
CONFIG=release
SETUP_ONLY=false

while [ $# -gt 0 ]; do
    case $1 in
        -c|--config) [ $# -ge 2 ] || die "$1 needs a value"; CONFIG=$2; shift ;;
        -s|--setup-only) SETUP_ONLY=true ;;
        -h|--help) usage; exit 0 ;;
        *) usage >&2; die "unknown option: $1" ;;
    esac
    shift
done

# ---------------------------------------------------------------- prerequisites

grep -q "^clusters\.config\.$CONFIG\.list=" "$ROOT/nbbuild/cluster.properties" \
    || die "unknown cluster config '$CONFIG' (see nbbuild/cluster.properties)"
[ -x "$NULLAWAY_DIR/gradlew" ] || die "no NullAway checkout at $NULLAWAY_DIR; set NULLAWAY_DIR"
command -v rsync >/dev/null || die "rsync is not on the PATH"
command -v ant >/dev/null || die "ant is not on the PATH"

# NetBeans modules are compiled for Java 21 and NullAway needs 21.0.8+.
JDK=${NULLAWAY_JDK:-}
if [ -z "$JDK" ] && [ -x /usr/libexec/java_home ]; then
    JDK=$(/usr/libexec/java_home -v 21 2>/dev/null || true)
fi
JDK=${JDK:-${JAVA_HOME:-}}
[ -x "$JDK/bin/javac" ] || die "JDK 21 not found; set NULLAWAY_JDK"
JAVAC_VERSION=$("$JDK/bin/javac" -version 2>&1)
case $JAVAC_VERSION in
    "javac 21.0."[0-7]|"javac 21"|"javac "[0-9]|"javac "[0-9].*|"javac 1"[0-9]*|"javac 20"*)
        die "need JDK 21.0.8 or later, but $JDK is '$JAVAC_VERSION'; set NULLAWAY_JDK" ;;
esac
export JAVA_HOME=$JDK

ANT_HOME_DIR=$(ant -diagnostics 2>/dev/null | sed -n 's/^ant\.home: //p' | head -1)
[ -f "$ANT_HOME_DIR/lib/ant-launcher.jar" ] || die "could not locate Ant's home directory"

mkdir -p "$OUT"
echo "JDK:      $JDK ($JAVAC_VERSION)"
echo "NullAway: $NULLAWAY_DIR"
echo "Output:   $OUT"

# --------------------------------------------------------------- build NullAway

step "Building NullAway"
# An init script lets us ask Gradle for the plugin's classpath without editing
# the NullAway checkout. A single configuration makes Gradle settle on one
# version of shared dependencies such as Guava.
cat > "$OUT/classpath.init.gradle" <<'GRADLE'
gradle.projectsEvaluated {
    // Init scripts also run for the nested buildSrc build, which has no such project.
    def p = gradle.rootProject.findProject(':nullaway')
    if (p != null) {
        def plugin = p.configurations.create('netbeansNullAwayPlugin') {
            canBeResolved = true
            canBeConsumed = false
            extendsFrom p.configurations.errorprone, p.configurations.implementation, p.configurations.api
        }
        p.tasks.register('writeNetBeansNullAwayClasspath') {
            dependsOn p.tasks.named('jar')
            def jarFile = p.tasks.named('jar').get().archiveFile
            def out = new File(System.getenv('NULLAWAY_CLASSPATH_FILE'))
            doLast {
                out.text = ([jarFile.get().asFile] + plugin.files).join(File.pathSeparator)
            }
        }
    }
}
GRADLE
(cd "$NULLAWAY_DIR" && NULLAWAY_CLASSPATH_FILE=$OUT/plugin-classpath.txt \
    ./gradlew --quiet --no-configuration-cache --init-script "$OUT/classpath.init.gradle" \
    :nullaway:writeNetBeansNullAwayClasspath)
PLUGIN_CP=$(cat "$OUT/plugin-classpath.txt")
case $PLUGIN_CP in
    *error_prone_core*) ;;
    *) die "Error Prone is missing from the NullAway classpath: $PLUGIN_CP" ;;
esac
echo "Plugin classpath: $OUT/plugin-classpath.txt"

if $SETUP_ONLY; then echo "Setup complete."; exit 0; fi

# --------------------------------------------------------------- check NetBeans

step "Copying the working tree to $SRC"
# Ant skips modules that are already built, so every run starts from a clean
# copy. Git-ignored files (build output, downloads) are left out.
rm -f "$WARNINGS" # never leave an old report behind
rm -rf "$SRC"
mkdir -p "$SRC"
(cd "$ROOT" && git ls-files -z --cached --others --exclude-standard \
    | while IFS= read -r -d '' f; do
          if [ -e "$f" ] || [ -L "$f" ]; then printf '%s\0' "$f"; fi
      done > "$OUT/files.lst"
 rsync -a --from0 --files-from="$OUT/files.lst" ./ "$SRC/")

# A few modules compile with -Werror, which would turn NullAway warnings into
# build failures. Drop it, in the copy only.
find "$SRC" -mindepth 4 -maxdepth 4 -path '*/nbproject/project.properties' \
    -exec grep -lE '^javac\.compilerargs=.*-Werror' {} + \
    | while IFS= read -r props; do
          sed '/^javac\.compilerargs=/s/ *-Werror//' "$props" > "$props.tmp"
          mv "$props.tmp" "$props"
      done

# One quoted argument: javac expects the plugin's options in the same argument.
PLUGIN="-Xplugin:ErrorProne -XepDisableAllChecks -Xep:NullAway:WARN"
PLUGIN="$PLUGIN -XepOpt:NullAway:AnnotatedPackages=$PACKAGES"
# @CheckForNull and @NonNull are recognised by name; @NullAllowed is NetBeans' own.
PLUGIN="$PLUGIN -XepOpt:NullAway:CustomNullableAnnotations=org.netbeans.api.annotations.common.NullAllowed"
# Generated PHP parser tables: constructors of 4500 statements that each read a
# field. NullAway's time is cubic in that, so they take hours and find nothing.
PLUGIN="$PLUGIN -XepExcludedPaths:.*/EncodedActionTable[0-9]+[.]java"
PLUGIN="$PLUGIN${NULLAWAY_OPTS:+ $NULLAWAY_OPTS}"
JAVAC_ARGS="\"$PLUGIN\" -XDcompilePolicy=simple --should-stop=ifError=FLOW"
# Error Prone only looks for NullAway if there is a processor path, and modules
# without dependencies have none. Where a module does set one, it comes later
# on the command line and wins; NullAway is then found on the JVM's classpath.
JAVAC_ARGS="$JAVAC_ARGS -processorpath \"${PLUGIN_CP%%:*}\""
JAVAC_ARGS="$JAVAC_ARGS -XDaddTypeAnnotationsToSymbol=true -Xmaxwarns 1000000 -Xmaxerrs 1000"

# javac runs inside Ant's JVM, so that JVM must open javac's internals.
JVM_ARGS=(-Xmx"${NULLAWAY_HEAP:-3g}")
for pkg in api file main model parser processing tree util; do
    JVM_ARGS+=("--add-exports=jdk.compiler/com.sun.tools.javac.$pkg=ALL-UNNAMED")
done
for pkg in code comp; do
    JVM_ARGS+=("--add-opens=jdk.compiler/com.sun.tools.javac.$pkg=ALL-UNNAMED")
done

step "Checking NetBeans (cluster config: $CONFIG)"
echo "The first run downloads third-party binaries. Log: $OUT/build.log"
# Ant is started directly so the plugin is on the JVM's own classpath. That
# loads it once for all modules and keeps it off the modules' classpaths.
status=0
(cd "$SRC" && "$JDK/bin/java" "${JVM_ARGS[@]}" \
    -cp "$ANT_HOME_DIR/lib/ant-launcher.jar:$PLUGIN_CP" -Dant.home="$ANT_HOME_DIR" \
    org.apache.tools.ant.launch.Launcher \
    -Dcluster.config="$CONFIG" \
    -Djavac.add.compilerargs="$JAVAC_ARGS" build-nozip) > "$OUT/build.log" 2>&1 || status=$?

# ---------------------------------------------------------------------- report

# Keep only NullAway's warnings, one per line: path:line: warning: [NullAway] message
# (the sed drops Ant's "[nb-javac]" prefix and the absolute part of the path).
grep -F 'warning: [NullAway] ' "$OUT/build.log" \
    | sed -E "s#^ *\[[^]]*\] *##; s#^$SRC/##" \
    | sort -u -t: -k1,1 -k2,2n -k3 > "$WARNINGS" || true

step "Results"
echo "$(wc -l < "$WARNINGS" | tr -d ' ') NullAway warnings: $WARNINGS"
echo "Full build log: $OUT/build.log"
if [ -s "$WARNINGS" ]; then
    echo; echo "Modules with the most warnings:"
    cut -d/ -f1,2 "$WARNINGS" | sort | uniq -c | sort -rn | sed -n 1,15p
fi
if [ "$status" -ne 0 ]; then
    echo
    echo "The build FAILED, so modules after the failure were not checked. Last lines of the log:"
    tail -25 "$OUT/build.log"
fi
exit "$status"
