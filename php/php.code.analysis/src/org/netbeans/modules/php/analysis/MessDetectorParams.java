/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */
package org.netbeans.modules.php.analysis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.netbeans.api.annotations.common.CheckForNull;
import org.netbeans.api.annotations.common.NullAllowed;
import org.openide.filesystems.FileObject;

public final class MessDetectorParams {

    @NullAllowed private List<String> ruleSets;
    @NullAllowed private FileObject ruleSetFile;
    @NullAllowed private String options;

    public List<String> getRuleSets() {
        return Collections.unmodifiableList(ruleSets);
    }

    MessDetectorParams setRuleSets(@NullAllowed List<String> ruleSets) {
        this.ruleSets = new ArrayList<>(ruleSets);
        return this;
    }

    @CheckForNull
    public FileObject getRuleSetFile() {
        return ruleSetFile;
    }

    MessDetectorParams setRuleSetFile(@NullAllowed FileObject ruleSetFile) {
        this.ruleSetFile = ruleSetFile;
        return this;
    }

    @CheckForNull
    public String getOptions() {
        return options;
    }

    MessDetectorParams setOptions(@NullAllowed String options) {
        this.options = options;
        return this;
    }
}
