package com.pavlos.cobol;

import com.intellij.lang.ASTNode;
import com.intellij.lang.ParserDefinition;
import com.intellij.lang.PsiParser;
import com.intellij.lexer.Lexer;
import com.intellij.openapi.project.Project;
import com.intellij.psi.FileViewProvider;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiFile;
import com.intellij.psi.TokenType;
import com.intellij.psi.tree.IFileElementType;
import com.intellij.psi.tree.TokenSet;
import com.pavlos.cobol.parser.CobolParser;
import com.pavlos.cobol.psi.CobolTypes;
import org.jetbrains.annotations.NotNull;

public class CobolParserDefinition implements ParserDefinition {

public static final IFileElementType FILE = new IFileElementType(Cobol.INSTANCE);
    private static final TokenSet WHITESPACES = TokenSet.create(TokenType.WHITE_SPACE);
    private static final TokenSet COMMENTS = TokenSet.EMPTY; // define when lexer has comment tokens
    private static final TokenSet STRINGS = TokenSet.create(CobolTypes.STRING_LITERAL);
    @Override
    public @NotNull Lexer createLexer(Project project) {
        return new CobolLexerAdapter();
    }

    @Override
    public @NotNull PsiParser createParser(Project project) {
        return new CobolParser();
    }

    @Override
    public @NotNull IFileElementType getFileNodeType() {
        return FILE;
    }

    @Override
    public @NotNull TokenSet getCommentTokens() {
        return COMMENTS;
    }

    @Override
    public @NotNull TokenSet getStringLiteralElements() {
        return STRINGS;
    }

    @Override
    public @NotNull TokenSet getWhitespaceTokens() {
        return WHITESPACES;
    }

    @Override
    public @NotNull PsiElement createElement(ASTNode node) {
        return CobolTypes.Factory.createElement(node);
    }

    @Override
    public @NotNull PsiFile createFile(@NotNull FileViewProvider viewProvider) {
        return new com.pavlos.cobol.psi.CobolFile(viewProvider);
    }
}
