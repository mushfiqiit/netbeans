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
package org.netbeans.modules.jshell.project;

import org.netbeans.api.annotations.common.CheckForNull;

import org.netbeans.api.annotations.common.NullAllowed;

/**
 *
 * @author sdedic
 */
public class RunOptionsModel {
    public enum LoaderPolicy {
        SYSTEM, CLASS, EVAL
    }
    
    private boolean         jshellEnabled;
    private LoaderPolicy    policy;
    @NullAllowed private String          loadClassName;
    @NullAllowed private String          methodName;
    @NullAllowed private String          fieldName;

    public boolean isJshellEnabled() {
        return jshellEnabled;
    }

    public void setJshellEnabled(boolean jshellEnabled) {
        this.jshellEnabled = jshellEnabled;
    }

    public LoaderPolicy getPolicy() {
        return policy;
    }

    public void setPolicy(LoaderPolicy policy) {
        this.policy = policy;
    }

    @CheckForNull
    public String getLoadClassName() {
        return loadClassName;
    }

    public void setLoadClassName(String loadClassName) {
        this.loadClassName = loadClassName;
    }

    @CheckForNull
    public String getMethodName() {
        return methodName;
    }

    public void setMethodName(String methodName) {
        this.methodName = methodName;
    }

    @CheckForNull
    public String getFieldName() {
        return fieldName;
    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }
}
