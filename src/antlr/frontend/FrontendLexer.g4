lexer grammar FrontendLexer;

TH_EACH   : 'th:each' ;
TH_TEXT   : 'th:text' ;
TH_SRC    : 'th:src' ;
TH_HREF   : 'th:href' ;
TH_OBJECT : 'th:object' ;
TH_FIELD  : 'th:field' ;
TH_ATTR   : 'th:' [a-zA-Z0-9_-]+ ;

DOCTYPE_OPEN : '<!DOCTYPE' [ \t\r\n]+ 'html' [ \t\r\n]* '>' ;
COMMENT      : '<!--' .*? '-->' -> skip ;
STYLE_BLOCK  : '<style' ( '>' | [ \t\r\n] .*? '>' ) .*? '</style>' -> skip ;
TAG_OPEN_END : '</' ;
TAG_SELF_END : '/>' ;
TAG_CLOSE    : '>' ;
TAG_OPEN     : '<' ;
ASSIGN       : '=' ;

TH_EXPR      : ('${' | '@{' | '*{') .*? '}' ;
STRING       : '"' (~["\r\n])* '"' | '\'' (~['\r\n])* '\'' ;
NUMBER       : [0-9]+ ('.' [0-9]+)? ;
IDENT        : [a-zA-Z_:][a-zA-Z0-9_.-]* ;

WS           : [ \t\r\n]+ -> skip ;