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

import org.eclipse.lsp4j.jsonrpc.messages.Either;
import org.eclipse.xtext.xbase.lib.Pure;
import org.eclipse.xtext.xbase.lib.util.ToStringBuilder;
import org.netbeans.api.annotations.common.CheckForNull;
import org.netbeans.api.annotations.common.NullAllowed;

/**
 *
 * @author Martin Entlicher
 */
public final class DecorationRenderOptions {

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
    @NullAllowed private ThemableDecorationRenderOptions dark;
    @NullAllowed private String fontStyle;
    @NullAllowed private String fontWeight;
    @NullAllowed private Either<String, URI> gutterIconPath;
    @NullAllowed private String gutterIconSize;
    private boolean isWholeLine;
    @NullAllowed private String letterSpacing;
    @NullAllowed private ThemableDecorationRenderOptions light;
    @NullAllowed private String opacity;
    @NullAllowed private String outline;
    @NullAllowed private Either<String, ThemeColor> outlineColor;
    @NullAllowed private String outlineStyle;
    @NullAllowed private String outlineWidth;
    @NullAllowed private Either<String, ThemeColor> overviewRulerColor;
    @NullAllowed private OverviewRulerLane overviewRulerLane;
    //private DecorationRangeBehavior rangeBehavior;
    @NullAllowed private String textDecoration;

    @Pure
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
        b.add("dark", dark);
        b.add("fontStyle", fontStyle);
        b.add("fontWeight", fontWeight);
        b.add("gutterIconPath", gutterIconPath);
        b.add("gutterIconSize", gutterIconSize);
        b.add("isWholeLine", isWholeLine);
        b.add("letterSpacing", letterSpacing);
        b.add("light", light);
        b.add("opacity", opacity);
        b.add("outline", outline);
        b.add("outlineColor", outlineColor);
        b.add("outlineStyle", outlineStyle);
        b.add("outlineWidth", outlineWidth);
        b.add("overviewRulerColor", overviewRulerColor);
        b.add("overviewRulerLane", overviewRulerLane);
        b.add("textDecoration", textDecoration);
        return b.toString();
    }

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
    public ThemableDecorationRenderOptions getDark() {
        return dark;
    }

    public void setDark(ThemableDecorationRenderOptions dark) {
        this.dark = dark;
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

    public boolean isIsWholeLine() {
        return isWholeLine;
    }

    public void setIsWholeLine(boolean isWholeLine) {
        this.isWholeLine = isWholeLine;
    }

    @CheckForNull
    public String getLetterSpacing() {
        return letterSpacing;
    }

    public void setLetterSpacing(String letterSpacing) {
        this.letterSpacing = letterSpacing;
    }

    @CheckForNull
    public ThemableDecorationRenderOptions getLight() {
        return light;
    }

    public void setLight(ThemableDecorationRenderOptions light) {
        this.light = light;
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
    public OverviewRulerLane getOverviewRulerLane() {
        return overviewRulerLane;
    }

    public void setOverviewRulerLane(OverviewRulerLane overviewRulerLane) {
        this.overviewRulerLane = overviewRulerLane;
    }

    @CheckForNull
    public String getTextDecoration() {
        return textDecoration;
    }

    public void setTextDecoration(String textDecoration) {
        this.textDecoration = textDecoration;
    }

    
}
