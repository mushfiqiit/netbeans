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
package org.netbeans.modules.java.lsp.server.explorer.api;

import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;
import org.eclipse.xtext.xbase.lib.Pure;
import org.eclipse.lsp4j.jsonrpc.validation.NonNull;
import org.netbeans.api.annotations.common.CheckForNull;
import org.netbeans.api.annotations.common.NullAllowed;

/**
 * Parameters for server > client notification about a changed node.
 * For nodes/nodeChanged notification. See {@link TreeViewService}.
 * @author sdedic
 */
public class NodeChangedParams {
    
    
    @NonNull
    private int rootId;
    
    /**
     * Id of the changed node, {@code null} if the entire tree (root) has changed.
     */
    @NullAllowed private Integer nodeId;
    
    /**
     * Types of change.
     */
    private Set<NodeChangeType>   types = EnumSet.noneOf(NodeChangeType.class);
    
    /**
     * Properties changed.
     */
    @NullAllowed private Set<String> changedProperties;
    
    public NodeChangedParams(int rootId) {
        this.rootId = rootId;
        this.nodeId = null;
    }

    public NodeChangedParams(int rootId, int nodeId) {
        this.rootId = rootId;
        this.nodeId = nodeId;
    }
    
    public void addType(NodeChangeType t) {
        types.add(t);
    }
    
    @Pure
    @NonNull
    public Set<NodeChangeType>  getTypes() {
        return types;
    }

    @Pure
    @NonNull
    public int getRootId() {
        return rootId;
    }

    @CheckForNull
    @Pure
    public Integer getNodeId() {
        return nodeId;
    }

    // needed for testing, as GSON deserializes the structure on the client side.
    public NodeChangedParams() {
    }

    public void setRootId(int rootId) {
        this.rootId = rootId;
    }

    public void setNodeId(Integer nodeId) {
        this.nodeId = nodeId;
    }
    
    public void addChangedProperty(String name) {
        if (this.changedProperties == null) {
            this.changedProperties = new HashSet<>();
        }
        this.changedProperties.add(name);
    }

    @CheckForNull
    @Pure
    public Set<String> getChangedProperties() {
        return changedProperties;
    }

    public void setChangedProperties(@NullAllowed Set<String> changedProperties) {
        this.changedProperties = changedProperties;
    }
    
    public NodeChangedParams merge(NodeChangedParams other) {
        if (other.getNodeId() != getNodeId() || other.getRootId() != getRootId()) {
            throw new IllegalArgumentException("Incompatible change: " + other);
        }
        this.types.addAll(other.getTypes());
        return this;
    }
}
