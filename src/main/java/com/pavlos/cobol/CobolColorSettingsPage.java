package com.pavlos.cobol;

import com.intellij.openapi.editor.colors.TextAttributesKey;
import com.intellij.openapi.options.colors.AttributesDescriptor;
import com.intellij.openapi.options.colors.ColorDescriptor;
import com.intellij.openapi.options.colors.ColorSettingsPage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.util.Map;

/**
 * Color settings page for the Cobol language.
 */
public class CobolColorSettingsPage implements ColorSettingsPage {

    private static final AttributesDescriptor[] DESCRIPTORS = new AttributesDescriptor[] {
            new AttributesDescriptor("Keyword", CobolSyntaxHighlighter.KEY),
            new AttributesDescriptor("Number / Value", CobolSyntaxHighlighter.VALUE),
            new AttributesDescriptor("Separator / Operator", CobolSyntaxHighlighter.SEPARATOR),
            new AttributesDescriptor("Bad character", CobolSyntaxHighlighter.BAD_CHARACTER)
    };

    @Override
    public @Nullable Icon getIcon() {
        return CobolIcons.FILE;
    }

    @Override
    public @NotNull String getDemoText() {
        // Demo text used in Settings | Editor | Color Scheme | Cobol
        return "       IDENTIFICATION DIVISION.\n" +
               "       PROGRAM-ID. HELLO.\n\n" +
               "       DATA DIVISION.\n" +
               "       WORKING-STORAGE SECTION.\n" +
               "       01  COUNTER          PIC 9(04) VALUE 0001.\n\n" +
               "       PROCEDURE DIVISION.\n" +
               "           DISPLAY \"HELLO WORLD\".\n" +
               "           IF COUNTER = 0001 THEN\n" +
               "              DISPLAY \"OK\"\n" +
               "           END-IF.\n" +
               "           STOP RUN.";
    }

    @Override
    public @Nullable Map<String, TextAttributesKey> getAdditionalHighlightingTagToDescriptorMap() {
        return null;
    }

    @Override
    public @NotNull AttributesDescriptor[] getAttributeDescriptors() {
        return DESCRIPTORS;
    }

    @Override
    public @NotNull ColorDescriptor[] getColorDescriptors() {
        return ColorDescriptor.EMPTY_ARRAY;
    }

    @Override
    public @NotNull String getDisplayName() {
        return "Cobol";
    }

    @Override
    public @NotNull com.intellij.openapi.fileTypes.SyntaxHighlighter getHighlighter() {
        return new CobolSyntaxHighlighter();
    }
}
