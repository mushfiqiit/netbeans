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
package org.netbeans.modules.java.lsp.server.project;

import java.net.URI;
import org.netbeans.api.annotations.common.NullAllowed;

/**
 *
 * @author sdedic
 */
public class LspProjectInfo {
    /**
     * Project's directory
     */
    @NullAllowed public URI  projectDirectory;
    
    /**
     * Project's name.
     */
    @NullAllowed public String name;
    
    /**
     * Project's display name as defined in project file(s)
     */
    @NullAllowed public String displayName;
    
    /**
     * The build system / project type. Ant, Gradle, Maven.
     */
    @NullAllowed public String projectType;
    
    /**
     * URIs of subprojects. Usually children of the project's own directory.
     */
    @NullAllowed public URI[] subprojects;
    
    /**
     * If part of a reactor or multi-project, the URI of the root project.
     */
    @NullAllowed public URI rootProject;
    
    /**
     * Supported project actions. Names.
     */
    @NullAllowed public String[] projectActionNames;
}
