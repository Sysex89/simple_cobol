package com.pavlos.cobol;

import com.intellij.lexer.Lexer;
import com.intellij.openapi.editor.DefaultLanguageHighlighterColors;
import com.intellij.openapi.editor.HighlighterColors;
import com.intellij.openapi.editor.colors.TextAttributesKey;
import com.intellij.openapi.fileTypes.SyntaxHighlighterBase;
import com.intellij.psi.TokenType;
import com.intellij.psi.tree.IElementType;
import org.jetbrains.annotations.NotNull;
import com.pavlos.cobol.psi.CobolTypes.*;

import java.util.Set;
import java.util.logging.Level;

import static com.intellij.openapi.editor.colors.TextAttributesKey.createTextAttributesKey;
import static com.pavlos.cobol.psi.CobolTypes.*;

public class CobolSyntaxHighlighter extends SyntaxHighlighterBase {

    // Text attributes for different token types
    public static final TextAttributesKey KEY =
            createTextAttributesKey("COBOL_KEYWORD", DefaultLanguageHighlighterColors.KEYWORD);
    public static final TextAttributesKey VALUE =
            createTextAttributesKey("COBOL_VALUE", DefaultLanguageHighlighterColors.STRING);
    public static final TextAttributesKey SEPARATOR =
            createTextAttributesKey("COBOL_SEPARATOR", DefaultLanguageHighlighterColors.OPERATION_SIGN);
    public static final TextAttributesKey BAD_CHARACTER =
            createTextAttributesKey("COBOL_BAD_CHARACTER", HighlighterColors.BAD_CHARACTER);

    // Arrays for highlighter
    private static final TextAttributesKey[] KEY_KEYS = new TextAttributesKey[]{KEY};
    private static final TextAttributesKey[] VALUE_KEYS = new TextAttributesKey[]{VALUE};
    private static final TextAttributesKey[] SEPARATOR_KEYS = new TextAttributesKey[]{SEPARATOR};
    private static final TextAttributesKey[] BAD_CHAR_KEYS = new TextAttributesKey[]{BAD_CHARACTER};
    private static final TextAttributesKey[] EMPTY_KEYS = new TextAttributesKey[0];

    @NotNull
    @Override
    public Lexer getHighlightingLexer() {
        return new CobolLexerAdapter();
    }

    @Override
    public TextAttributesKey @NotNull [] getTokenHighlights(IElementType tokenType) {
        // Group tokens by type
        Set<IElementType> keywords = Set.of(CURRENCY, IDENTIFIER); // Add more COBOL keywords if needed
        Set<IElementType> numbers = Set.of(INTEGER, LEVEL_NUMBER, LINE_NUMBER);
        Set<IElementType> strings = Set.of(STRING_LITERAL, PICCHAR);
        Set<IElementType> operators = Set.of(RELOP_EQ, RELOP_EQH, RELOP_EQL, RELOP_H, RELOP_L, RELOP_NEQ);
        Set<IElementType> punctuation = Set.of(DOT, LPAREN, RPAREN);

        if (keywords.contains(tokenType)) return KEY_KEYS;
        if (numbers.contains(tokenType)) return VALUE_KEYS;
        if (strings.contains(tokenType)) return VALUE_KEYS;
        if (operators.contains(tokenType)) return SEPARATOR_KEYS;
        if (punctuation.contains(tokenType)) return SEPARATOR_KEYS;

        if (tokenType.equals(TokenType.BAD_CHARACTER)) return BAD_CHAR_KEYS;

        return EMPTY_KEYS;
    }
}
