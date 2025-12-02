package com.pavlos.cobol.psi;

import com.intellij.extapi.psi.PsiFileBase;
import com.intellij.openapi.fileTypes.FileType;
import com.pavlos.cobol.CobolFiletype;
import com.pavlos.cobol.Cobol;
import com.intellij.psi.FileViewProvider;
import org.jetbrains.annotations.NotNull;


public class CobolFile extends PsiFileBase {

    public CobolFile(@NotNull FileViewProvider viewProvider) {
        super(viewProvider, Cobol.INSTANCE);
    }

    @NotNull
    @Override
    public FileType getFileType() {
        return CobolFiletype.INSTANCE;
    }

    @Override
    public String toString() {
        return "Cobol File";
    }

}