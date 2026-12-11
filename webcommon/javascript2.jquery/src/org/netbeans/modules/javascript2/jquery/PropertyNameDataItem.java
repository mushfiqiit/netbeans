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
package org.netbeans.modules.javascript2.jquery;

import org.netbeans.api.annotations.common.CheckForNull;

import org.netbeans.api.annotations.common.NullAllowed;

/**
 *
 * @author Petr Pisl
 */
public class PropertyNameDataItem {
    
    private final String name;
    @NullAllowed private final String type;
    @NullAllowed private final String documentation;
    @NullAllowed private final String template;

    public PropertyNameDataItem(String name, @NullAllowed String type, @NullAllowed String documentation, @NullAllowed String template) {
        this.name = name;
        this.type = type;
        this.documentation = documentation;
        this.template = template;
    }

    public String getName() {
        return name;
    }

    @CheckForNull
    public String getType() {
        return type;
    }

    @CheckForNull
    public String getDocumentation() {
        return documentation;
    }

    @CheckForNull
    public String getTemplate() {
        return template;
    }
    
}
