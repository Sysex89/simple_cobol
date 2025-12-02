package com.pavlos.cobol;

import com.intellij.lexer.FlexLexer;
import com.intellij.psi.tree.IElementType;
import com.intellij.psi.TokenType;
import static com.pavlos.cobol.psi.CobolTypes.*;



%%

%class CobolLexer
%implements FlexLexer
%unicode
%line
%column
%function advance
%type IElementType
%eof{  return;
%eof}

%state PIC

WHITE_SPACE = [ \t\f\e\n]+
INTEGER        = [0-9]+
IDENTIFIER     = [A-Za-z_][A-Za-z0-9_-]*
IDENT_START      = [A-Za-z]
// Accept classic COBOL level numbers with optional leading 0 for 1-9
LEVEL_NUM_TWOD = (0?[1-9]|[1-4][0-9]|66|77|88)
SQUOTE_STRING='[^'\n]*'
DQUOTE_STRING=\"[^\"\n]*\"
CURRENCY_CH=[^\r\n0-9A-Za-z*+\-\/,\.;()=\'\" <>]
PIC_TWO     = ("CR"|"DB")
PIC_ONE     = [ABEGPSVXZabegpsvxz90\+\-\*\$]

%%

<YYINITIAL>{WHITE_SPACE}                  { return TokenType.WHITE_SPACE; }
<YYINITIAL>^[ \t]*{INTEGER}               { return LINE_NUMBER; }

// Enter PIC mode only after the PIC/PICTURE keyword so that PICCHARs are
// produced exclusively within picture strings. Outside of PIC mode, digits like
// 0..9 must be tokenized as INTEGER so VALUE 0 is parsed correctly.
<YYINITIAL>[Pp][Ii][Cc]                   { yybegin(PIC); return IDENTIFIER; }
<YYINITIAL>[Pp][Ii][Cc][Tt][Uu][Rr][Ee]   { yybegin(PIC); return IDENTIFIER; }

// Strict level-number: only in Area A (column >= 8; yycolumn is 0-based so >=7)
// and only when followed by whitespace and an identifier start
<YYINITIAL>{LEVEL_NUM_TWOD} / {WHITE_SPACE}{IDENT_START}     {
    // If in sequence area (columns 1-6), treat as LINE_NUMBER
    if (yycolumn <= 2 && yylength() <= 3) {
        return LINE_NUMBER;
    }
    // Only accept as LEVEL_NUMBER if starting in Area A (col >= 8)
    if (yycolumn >= 3) {
        return LEVEL_NUMBER;
    }
    // Otherwise, treat it as a normal integer
    return INTEGER;
}
<YYINITIAL>{INTEGER}                     {
    // Treat integers in the COBOL sequence number area (columns 1-6) as LINE_NUMBER
    // Note: yycolumn is 0-based and points to the start column of this token
    if (yycolumn <= 2 && yylength() <= 3) {
        return LINE_NUMBER;
    }
    return INTEGER;
}
<YYINITIAL>{IDENTIFIER}                  { return IDENTIFIER; }
<YYINITIAL>{CURRENCY_CH}                 { return CURRENCY; }
<YYINITIAL>{SQUOTE_STRING}               { return STRING_LITERAL; }
<YYINITIAL>{DQUOTE_STRING}               { return STRING_LITERAL; }
<YYINITIAL>\.                            { return DOT; }
<YYINITIAL>\(                            { return LPAREN; }
<YYINITIAL>\)                            { return RPAREN; }
<YYINITIAL>\=                            { return RELOP_EQ; }
<YYINITIAL>"<>"                          { return RELOP_NEQ; }
<YYINITIAL>"<"                           { return RELOP_L; }
<YYINITIAL>">"                           { return RELOP_H; }
<YYINITIAL>">="                          { return RELOP_EQH; }
<YYINITIAL>"<="                          { return RELOP_EQL; }


<YYINITIAL>.                  { return TokenType.BAD_CHARACTER; }

// =========================
// PIC state rules
// =========================
<PIC>{WHITE_SPACE}                        { return TokenType.WHITE_SPACE; }
<PIC>[Ii][Ss]                             { return IDENTIFIER; }
<PIC>{PIC_TWO}                            { return PICCHAR; }
<PIC>{PIC_ONE}                            { return PICCHAR; }
<PIC>{CURRENCY_CH}                        { return CURRENCY; }
<PIC>\(                                   { return LPAREN; }
<PIC>\)                                   { return RPAREN; }
<PIC>{INTEGER}                            { return INTEGER; }
<PIC>{IDENTIFIER}                         { yypushback(yylength()); yybegin(YYINITIAL); }
<PIC>.                                    { yypushback(1); yybegin(YYINITIAL); }