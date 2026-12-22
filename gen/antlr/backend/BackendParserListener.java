// Generated from C:/Users/DELL/compiler_projrcet/src/antlr/backend/BackendParser.g4 by ANTLR 4.13.1
package antlr.backend;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link BackendParser}.
 */
public interface BackendParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link BackendParser#compilationUnit}.
	 * @param ctx the parse tree
	 */
	void enterCompilationUnit(BackendParser.CompilationUnitContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#compilationUnit}.
	 * @param ctx the parse tree
	 */
	void exitCompilationUnit(BackendParser.CompilationUnitContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#packageDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterPackageDeclaration(BackendParser.PackageDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#packageDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitPackageDeclaration(BackendParser.PackageDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#importDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterImportDeclaration(BackendParser.ImportDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#importDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitImportDeclaration(BackendParser.ImportDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#qualifiedName}.
	 * @param ctx the parse tree
	 */
	void enterQualifiedName(BackendParser.QualifiedNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#qualifiedName}.
	 * @param ctx the parse tree
	 */
	void exitQualifiedName(BackendParser.QualifiedNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#classDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterClassDeclaration(BackendParser.ClassDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#classDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitClassDeclaration(BackendParser.ClassDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#member}.
	 * @param ctx the parse tree
	 */
	void enterMember(BackendParser.MemberContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#member}.
	 * @param ctx the parse tree
	 */
	void exitMember(BackendParser.MemberContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#modifier}.
	 * @param ctx the parse tree
	 */
	void enterModifier(BackendParser.ModifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#modifier}.
	 * @param ctx the parse tree
	 */
	void exitModifier(BackendParser.ModifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#annotation}.
	 * @param ctx the parse tree
	 */
	void enterAnnotation(BackendParser.AnnotationContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#annotation}.
	 * @param ctx the parse tree
	 */
	void exitAnnotation(BackendParser.AnnotationContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#annotationArguments}.
	 * @param ctx the parse tree
	 */
	void enterAnnotationArguments(BackendParser.AnnotationArgumentsContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#annotationArguments}.
	 * @param ctx the parse tree
	 */
	void exitAnnotationArguments(BackendParser.AnnotationArgumentsContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#annotationPair}.
	 * @param ctx the parse tree
	 */
	void enterAnnotationPair(BackendParser.AnnotationPairContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#annotationPair}.
	 * @param ctx the parse tree
	 */
	void exitAnnotationPair(BackendParser.AnnotationPairContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#type}.
	 * @param ctx the parse tree
	 */
	void enterType(BackendParser.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#type}.
	 * @param ctx the parse tree
	 */
	void exitType(BackendParser.TypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#typeArguments}.
	 * @param ctx the parse tree
	 */
	void enterTypeArguments(BackendParser.TypeArgumentsContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#typeArguments}.
	 * @param ctx the parse tree
	 */
	void exitTypeArguments(BackendParser.TypeArgumentsContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#fieldDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterFieldDeclaration(BackendParser.FieldDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#fieldDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitFieldDeclaration(BackendParser.FieldDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#methodDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterMethodDeclaration(BackendParser.MethodDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#methodDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitMethodDeclaration(BackendParser.MethodDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#constructorDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterConstructorDeclaration(BackendParser.ConstructorDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#constructorDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitConstructorDeclaration(BackendParser.ConstructorDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#parameterList}.
	 * @param ctx the parse tree
	 */
	void enterParameterList(BackendParser.ParameterListContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#parameterList}.
	 * @param ctx the parse tree
	 */
	void exitParameterList(BackendParser.ParameterListContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#parameter}.
	 * @param ctx the parse tree
	 */
	void enterParameter(BackendParser.ParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#parameter}.
	 * @param ctx the parse tree
	 */
	void exitParameter(BackendParser.ParameterContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(BackendParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(BackendParser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(BackendParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(BackendParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#localVariableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterLocalVariableDeclaration(BackendParser.LocalVariableDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#localVariableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitLocalVariableDeclaration(BackendParser.LocalVariableDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void enterReturnStatement(BackendParser.ReturnStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void exitReturnStatement(BackendParser.ReturnStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(BackendParser.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(BackendParser.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#methodCall}.
	 * @param ctx the parse tree
	 */
	void enterMethodCall(BackendParser.MethodCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#methodCall}.
	 * @param ctx the parse tree
	 */
	void exitMethodCall(BackendParser.MethodCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#arguments}.
	 * @param ctx the parse tree
	 */
	void enterArguments(BackendParser.ArgumentsContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#arguments}.
	 * @param ctx the parse tree
	 */
	void exitArguments(BackendParser.ArgumentsContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(BackendParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(BackendParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#primary}.
	 * @param ctx the parse tree
	 */
	void enterPrimary(BackendParser.PrimaryContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#primary}.
	 * @param ctx the parse tree
	 */
	void exitPrimary(BackendParser.PrimaryContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteral(BackendParser.LiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteral(BackendParser.LiteralContext ctx);
}