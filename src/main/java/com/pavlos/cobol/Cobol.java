package com.pavlos.cobol;
import com.intellij.lang.Language;

public class Cobol extends Language {
    public static final Cobol INSTANCE = new Cobol();

    private Cobol() {
        super("Cobol");
    }
}
