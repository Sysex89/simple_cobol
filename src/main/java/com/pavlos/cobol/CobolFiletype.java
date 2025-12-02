package com.pavlos.cobol;

import com.intellij.openapi.fileTypes.LanguageFileType;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;

public final class CobolFiletype extends LanguageFileType {
    public static final CobolFiletype INSTANCE = new CobolFiletype();


    private CobolFiletype() {
        super(Cobol.INSTANCE);
    }

    @NotNull
    @Override
    public String getName(){
        return "Cobol File";
    }

    @NotNull
    @Override
    public String getDescription(){
        return "Cobol language file";
    }

    @NotNull
    @Override
    public String getDefaultExtension(){
        return "cbl";
    }


    @Override
    public Icon getIcon(){
        return CobolIcons.FILE;
    }

}
