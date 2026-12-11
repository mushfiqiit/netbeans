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

package org.netbeans.libs.jstestdriver.api;

import org.netbeans.api.annotations.common.CheckForNull;

import org.netbeans.api.annotations.common.NullAllowed;

/**
 *
 */
public final class BrowserInfo {
    @NullAllowed private String name;
    @NullAllowed private String version;
    @NullAllowed private String os;

    public BrowserInfo(@NullAllowed String name, @NullAllowed String version, @NullAllowed String os) {
        this.name = name;
        this.version = version;
        this.os = os;
    }

    @CheckForNull
    public String getName() {
        return name;
    }

    @CheckForNull
    public String getVersion() {
        return version;
    }

    @CheckForNull
    public String getOs() {
        return os;
    }

    public String getDisplayName() {
        return name + " (" + os + "," + version + ")";
    }

}
