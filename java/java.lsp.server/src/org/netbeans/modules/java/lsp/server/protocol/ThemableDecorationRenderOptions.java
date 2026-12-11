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
package org.netbeans.modules.java.lsp.server.protocol;

import java.net.URI;
import java.util.Objects;
import org.eclipse.lsp4j.jsonrpc.messages.Either;
import org.eclipse.xtext.xbase.lib.util.ToStringBuilder;
import org.netbeans.api.annotations.common.CheckForNull;
import org.netbeans.api.annotations.common.NullAllowed;

/**
 *
 * @author Martin Entlicher
 */
public final class ThemableDecorationRenderOptions {

    @NullAllowed private ThemableDecorationAttachmentRenderOptions after;
    @NullAllowed private Either<String, ThemeColor> backgroundColor;
    @NullAllowed private ThemableDecorationAttachmentRenderOptions before;
    @NullAllowed private String border;
    @NullAllowed private Either<String, ThemeColor> borderColor;
    @NullAllowed private String borderRadius;
    @NullAllowed private String borderSpacing;
    @NullAllowed private String borderStyle;
    @NullAllowed private String borderWidth;
    @NullAllowed private Either<String, ThemeColor> color;
    @NullAllowed private String cursor;
    @NullAllowed private String fontStyle;
    @NullAllowed private String fontWeight;
    @NullAllowed private Either<String, URI> gutterIconPath;
    @NullAllowed private String gutterIconSize;
    @NullAllowed private String letterSpacing;
    @NullAllowed private String opacity;
    @NullAllowed private String outline;
    @NullAllowed private Either<String, ThemeColor> outlineColor;
    @NullAllowed private String outlineStyle;
    @NullAllowed private String outlineWidth;
    @NullAllowed private Either<String, ThemeColor> overviewRulerColor;
    @NullAllowed private String textDecoration;

    @CheckForNull
    public ThemableDecorationAttachmentRenderOptions getAfter() {
        return after;
    }

    public void setAfter(ThemableDecorationAttachmentRenderOptions after) {
        this.after = after;
    }

    @CheckForNull
    public Either<String, ThemeColor> getBackgroundColor() {
        return backgroundColor;
    }

    public void setBackgroundColor(Either<String, ThemeColor> backgroundColor) {
        this.backgroundColor = backgroundColor;
    }

    @CheckForNull
    public ThemableDecorationAttachmentRenderOptions getBefore() {
        return before;
    }

    public void setBefore(ThemableDecorationAttachmentRenderOptions before) {
        this.before = before;
    }

    @CheckForNull
    public String getBorder() {
        return border;
    }

    public void setBorder(String border) {
        this.border = border;
    }

    @CheckForNull
    public Either<String, ThemeColor> getBorderColor() {
        return borderColor;
    }

    public void setBorderColor(Either<String, ThemeColor> borderColor) {
        this.borderColor = borderColor;
    }

    @CheckForNull
    public String getBorderRadius() {
        return borderRadius;
    }

    public void setBorderRadius(String borderRadius) {
        this.borderRadius = borderRadius;
    }

    @CheckForNull
    public String getBorderSpacing() {
        return borderSpacing;
    }

    public void setBorderSpacing(String borderSpacing) {
        this.borderSpacing = borderSpacing;
    }

    @CheckForNull
    public String getBorderStyle() {
        return borderStyle;
    }

    public void setBorderStyle(String borderStyle) {
        this.borderStyle = borderStyle;
    }

    @CheckForNull
    public String getBorderWidth() {
        return borderWidth;
    }

    public void setBorderWidth(String borderWidth) {
        this.borderWidth = borderWidth;
    }

    @CheckForNull
    public Either<String, ThemeColor> getColor() {
        return color;
    }

    public void setColor(Either<String, ThemeColor> color) {
        this.color = color;
    }

    @CheckForNull
    public String getCursor() {
        return cursor;
    }

    public void setCursor(String cursor) {
        this.cursor = cursor;
    }

    @CheckForNull
    public String getFontStyle() {
        return fontStyle;
    }

    public void setFontStyle(String fontStyle) {
        this.fontStyle = fontStyle;
    }

    @CheckForNull
    public String getFontWeight() {
        return fontWeight;
    }

    public void setFontWeight(String fontWeight) {
        this.fontWeight = fontWeight;
    }

    @CheckForNull
    public Either<String, URI> getGutterIconPath() {
        return gutterIconPath;
    }

    public void setGutterIconPath(Either<String, URI> gutterIconPath) {
        this.gutterIconPath = gutterIconPath;
    }

    @CheckForNull
    public String getGutterIconSize() {
        return gutterIconSize;
    }

    public void setGutterIconSize(String gutterIconSize) {
        this.gutterIconSize = gutterIconSize;
    }

    @CheckForNull
    public String getLetterSpacing() {
        return letterSpacing;
    }

    public void setLetterSpacing(String letterSpacing) {
        this.letterSpacing = letterSpacing;
    }

    @CheckForNull
    public String getOpacity() {
        return opacity;
    }

    public void setOpacity(String opacity) {
        this.opacity = opacity;
    }

    @CheckForNull
    public String getOutline() {
        return outline;
    }

    public void setOutline(String outline) {
        this.outline = outline;
    }

    @CheckForNull
    public Either<String, ThemeColor> getOutlineColor() {
        return outlineColor;
    }

    public void setOutlineColor(Either<String, ThemeColor> outlineColor) {
        this.outlineColor = outlineColor;
    }

    @CheckForNull
    public String getOutlineStyle() {
        return outlineStyle;
    }

    public void setOutlineStyle(String outlineStyle) {
        this.outlineStyle = outlineStyle;
    }

    @CheckForNull
    public String getOutlineWidth() {
        return outlineWidth;
    }

    public void setOutlineWidth(String outlineWidth) {
        this.outlineWidth = outlineWidth;
    }

    @CheckForNull
    public Either<String, ThemeColor> getOverviewRulerColor() {
        return overviewRulerColor;
    }

    public void setOverviewRulerColor(Either<String, ThemeColor> overviewRulerColor) {
        this.overviewRulerColor = overviewRulerColor;
    }

    @CheckForNull
    public String getTextDecoration() {
        return textDecoration;
    }

    public void setTextDecoration(String textDecoration) {
        this.textDecoration = textDecoration;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 37 * hash + Objects.hashCode(this.after);
        hash = 37 * hash + Objects.hashCode(this.backgroundColor);
        hash = 37 * hash + Objects.hashCode(this.before);
        hash = 37 * hash + Objects.hashCode(this.border);
        hash = 37 * hash + Objects.hashCode(this.borderColor);
        hash = 37 * hash + Objects.hashCode(this.borderRadius);
        hash = 37 * hash + Objects.hashCode(this.borderSpacing);
        hash = 37 * hash + Objects.hashCode(this.borderStyle);
        hash = 37 * hash + Objects.hashCode(this.borderWidth);
        hash = 37 * hash + Objects.hashCode(this.color);
        hash = 37 * hash + Objects.hashCode(this.cursor);
        hash = 37 * hash + Objects.hashCode(this.fontStyle);
        hash = 37 * hash + Objects.hashCode(this.fontWeight);
        hash = 37 * hash + Objects.hashCode(this.gutterIconPath);
        hash = 37 * hash + Objects.hashCode(this.gutterIconSize);
        hash = 37 * hash + Objects.hashCode(this.letterSpacing);
        hash = 37 * hash + Objects.hashCode(this.opacity);
        hash = 37 * hash + Objects.hashCode(this.outline);
        hash = 37 * hash + Objects.hashCode(this.outlineColor);
        hash = 37 * hash + Objects.hashCode(this.outlineStyle);
        hash = 37 * hash + Objects.hashCode(this.outlineWidth);
        hash = 37 * hash + Objects.hashCode(this.overviewRulerColor);
        hash = 37 * hash + Objects.hashCode(this.textDecoration);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final ThemableDecorationRenderOptions other = (ThemableDecorationRenderOptions) obj;
        if (!Objects.equals(this.border, other.border)) {
            return false;
        }
        if (!Objects.equals(this.borderRadius, other.borderRadius)) {
            return false;
        }
        if (!Objects.equals(this.borderSpacing, other.borderSpacing)) {
            return false;
        }
        if (!Objects.equals(this.borderStyle, other.borderStyle)) {
            return false;
        }
        if (!Objects.equals(this.borderWidth, other.borderWidth)) {
            return false;
        }
        if (!Objects.equals(this.cursor, other.cursor)) {
            return false;
        }
        if (!Objects.equals(this.fontStyle, other.fontStyle)) {
            return false;
        }
        if (!Objects.equals(this.fontWeight, other.fontWeight)) {
            return false;
        }
        if (!Objects.equals(this.gutterIconSize, other.gutterIconSize)) {
            return false;
        }
        if (!Objects.equals(this.letterSpacing, other.letterSpacing)) {
            return false;
        }
        if (!Objects.equals(this.opacity, other.opacity)) {
            return false;
        }
        if (!Objects.equals(this.outline, other.outline)) {
            return false;
        }
        if (!Objects.equals(this.outlineStyle, other.outlineStyle)) {
            return false;
        }
        if (!Objects.equals(this.outlineWidth, other.outlineWidth)) {
            return false;
        }
        if (!Objects.equals(this.textDecoration, other.textDecoration)) {
            return false;
        }
        if (!Objects.equals(this.after, other.after)) {
            return false;
        }
        if (!Objects.equals(this.backgroundColor, other.backgroundColor)) {
            return false;
        }
        if (!Objects.equals(this.before, other.before)) {
            return false;
        }
        if (!Objects.equals(this.borderColor, other.borderColor)) {
            return false;
        }
        if (!Objects.equals(this.color, other.color)) {
            return false;
        }
        if (!Objects.equals(this.gutterIconPath, other.gutterIconPath)) {
            return false;
        }
        if (!Objects.equals(this.outlineColor, other.outlineColor)) {
            return false;
        }
        if (!Objects.equals(this.overviewRulerColor, other.overviewRulerColor)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        ToStringBuilder b = new ToStringBuilder(this);
        b.add("after", after);
        b.add("backgroundColor", backgroundColor);
        b.add("before", before);
        b.add("border", border);
        b.add("borderColor", borderColor);
        b.add("borderRadius", borderRadius);
        b.add("borderSpacing", borderSpacing);
        b.add("borderStyle", borderStyle);
        b.add("borderWidth", borderWidth);
        b.add("color", color);
        b.add("cursor", cursor);
        b.add("fontStyle", fontStyle);
        b.add("fontWeight", fontWeight);
        b.add("gutterIconPath", gutterIconPath);
        b.add("gutterIconSize", gutterIconSize);
        b.add("letterSpacing", letterSpacing);
        b.add("opacity", opacity);
        b.add("outline", outline);
        b.add("outlineColor", outlineColor);
        b.add("outlineStyle", outlineStyle);
        b.add("outlineWidth", outlineWidth);
        b.add("overviewRulerColor", overviewRulerColor);
        b.add("textDecoration", textDecoration);
        return b.toString();
    }

    
}
