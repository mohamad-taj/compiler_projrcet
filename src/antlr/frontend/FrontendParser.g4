parser grammar FrontendParser;

options { tokenVocab=FrontendLexer; }

document
    : doctype? element* EOF
    ;

doctype
    : DOCTYPE_OPEN
    ;

element
    : TAG_OPEN tagName attribute* TAG_SELF_END
    | TAG_OPEN tagName attribute* TAG_CLOSE content* TAG_OPEN_END tagName TAG_CLOSE
    ;

tagName
    : IDENT
    ;

attribute
    : thymeleafAttr ASSIGN (TH_EXPR | STRING)
    | IDENT ASSIGN (TH_EXPR | STRING)
    | IDENT
    ;

thymeleafAttr
    : TH_EACH
    | TH_TEXT
    | TH_SRC
    | TH_HREF
    | TH_OBJECT
    | TH_FIELD
    | TH_ATTR
    ;

content
    : element
    | textContent
    ;

textContent
    : (IDENT | NUMBER | TH_EXPR | STRING)+
    ;