lexer grammar BackendLexer;

//Keywords

PACKAGE     : 'package';
IMPORT      : 'import';
CLASS       : 'class';
EXTENDS     : 'extends';

PUBLIC      : 'public';
PRIVATE     : 'private';
PROTECTED   : 'protected';
STATIC      : 'static';
FINAL       : 'final';
SYNCHRONIZED: 'synchronized';

VOID        : 'void';
INT         : 'int';
LONG        : 'long';
DOUBLE      : 'double';
BOOLEAN     : 'boolean';

RETURN      : 'return';
NEW         : 'new';
THIS        : 'this';

IF          : 'if';
ELSE        : 'else';
FOR         : 'for';

TRUE        : 'true';
FALSE       : 'false';
NULL        : 'null';

//Separators

AT          : '@';
LPAREN      : '(';
RPAREN      : ')';
LBRACE      : '{';
RBRACE      : '}';
LBRACK      : '[';
RBRACK      : ']';
SEMI        : ';';
COMMA       : ',';
DOT         : '.';
COLON       : ':';

//Operators

ASSIGN      : '=';
EQ          : '==';
NE          : '!=';
LT          : '<';
GT          : '>';
LE          : '<=';
GE          : '>=';

AND         : '&&';
OR          : '||';
NOT         : '!';

PLUS        : '+';
MINUS       : '-';
STAR        : '*';
DIV         : '/';
MOD         : '%';

//Identifiers

IDENTIFIER
    : [a-zA-Z_$] [a-zA-Z_$0-9]*
    ;

//Literals

INTEGER
    : [0-9]+ [lL]?
    ;

DECIMAL
    : [0-9]+ '.' [0-9]+ [dDfF]?
    ;

STRING
    : '"' ('\\' [btnfr"'\\] | ~["\\\r\n])* '"'
    ;

//Comments

LINE_COMMENT
    : '//' ~[\r\n]* -> skip
    ;

BLOCK_COMMENT
    : '/*' .*? '*/' -> skip
    ;

//Whitespace

WS
    : [ \t\r\n]+ -> skip
    ;