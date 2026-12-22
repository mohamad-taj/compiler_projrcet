
parser grammar BackendParser;

options {
    tokenVocab = BackendLexer;
}

// ==================== Main Rule ====================

compilationUnit
    : packageDeclaration?
      importDeclaration*
      classDeclaration+
      EOF
    ;

// ==================== Package and Imports ====================

packageDeclaration
    : PACKAGE qualifiedName SEMI
    ;

importDeclaration
    : IMPORT STATIC? qualifiedName (DOT STAR)? SEMI
    ;

qualifiedName
    : IDENTIFIER (DOT IDENTIFIER)*
    ;

// ==================== Class Declaration ====================

classDeclaration
    : annotation*
      modifier*
      CLASS IDENTIFIER
      (EXTENDS type)?
      LBRACE member* RBRACE
    ;

member
    : fieldDeclaration
    | methodDeclaration
    | constructorDeclaration
    ;

// ==================== Modifiers ====================

modifier
    : PUBLIC
    | PRIVATE
    | PROTECTED
    | STATIC
    | FINAL
    | SYNCHRONIZED
    ;

// ==================== Annotations ====================

annotation
    : AT qualifiedName
      (LPAREN annotationArguments? RPAREN)?
    ;

annotationArguments
    : annotationPair (COMMA annotationPair)*
    | expression
    ;

annotationPair
    : IDENTIFIER ASSIGN expression
    ;

// ==================== Data Types ====================

type
    : (INT
      | LONG
      | DOUBLE
      | BOOLEAN
      | qualifiedName typeArguments?)
      (LBRACK RBRACK)*
    ;

typeArguments
    : LT type (COMMA type)* GT
    ;

// ==================== Fields ====================

fieldDeclaration
    : annotation*
      modifier*
      type IDENTIFIER
      (ASSIGN expression)?
      SEMI
    ;

// ==================== Methods ====================

methodDeclaration
    : annotation*
      modifier*
      (type | VOID)
      IDENTIFIER
      LPAREN parameterList? RPAREN
      block
    ;

constructorDeclaration
    : modifier*
      IDENTIFIER
      LPAREN parameterList? RPAREN
      block
    ;

// ==================== Parameters ====================

parameterList
    : parameter (COMMA parameter)*
    ;

parameter
    : annotation* FINAL? type IDENTIFIER
    ;

// ==================== Blocks ====================

block
    : LBRACE statement* RBRACE
    ;

// ==================== Statements ====================

statement
    : block
    | localVariableDeclaration SEMI
    | returnStatement
    | IF LPAREN expression RPAREN
      statement (ELSE statement)?
    | FOR LPAREN type IDENTIFIER COLON
      expression RPAREN statement
    | assignment SEMI
    | methodCall SEMI
    ;

localVariableDeclaration
    : FINAL? type IDENTIFIER
      (ASSIGN expression)?
    ;

// ==================== Return Statement ====================

returnStatement
    : RETURN expression? SEMI
    ;

// ==================== Assignment ====================

assignment
    : (THIS DOT)? qualifiedName
      ASSIGN expression
    ;

// ==================== Method Calls ====================

methodCall
    : (THIS DOT)? qualifiedName arguments
    ;

arguments
    : LPAREN
      (expression (COMMA expression)*)?
      RPAREN
    ;

// ==================== Expressions ====================

expression
    : primary
    | expression DOT IDENTIFIER arguments?
    | (NOT | MINUS | PLUS) expression
    | expression (STAR | DIV | MOD) expression
    | expression (PLUS | MINUS) expression
    | expression (LT | GT | LE | GE) expression
    | expression (EQ | NE) expression
    | expression AND expression
    | expression OR expression
    ;

// ==================== Primary Expressions ====================

primary
    : literal
    | THIS
    | qualifiedName arguments?
    | NEW qualifiedName
      (typeArguments | LT GT)?
      arguments
    | LPAREN expression RPAREN
    ;

// ==================== Literal Values ====================

literal
    : STRING
    | INTEGER
    | DECIMAL
    | TRUE
    | FALSE
    | NULL
    ;
