// Generated from C:/Users/DELL/compiler_projrcet/src/antlr/backend/BackendParser.g4 by ANTLR 4.13.1
package antlr.backend;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link BackendParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface BackendParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link BackendParser#compilationUnit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCompilationUnit(BackendParser.CompilationUnitContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#packageDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPackageDeclaration(BackendParser.PackageDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#importDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportDeclaration(BackendParser.ImportDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#qualifiedName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitQualifiedName(BackendParser.QualifiedNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#classDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassDeclaration(BackendParser.ClassDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#member}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMember(BackendParser.MemberContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#modifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitModifier(BackendParser.ModifierContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#annotation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnnotation(BackendParser.AnnotationContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#annotationArguments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnnotationArguments(BackendParser.AnnotationArgumentsContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#annotationPair}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnnotationPair(BackendParser.AnnotationPairContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType(BackendParser.TypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#typeArguments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeArguments(BackendParser.TypeArgumentsContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#fieldDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFieldDeclaration(BackendParser.FieldDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#methodDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodDeclaration(BackendParser.MethodDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#constructorDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstructorDeclaration(BackendParser.ConstructorDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#parameterList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameterList(BackendParser.ParameterListContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#parameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameter(BackendParser.ParameterContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(BackendParser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(BackendParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#localVariableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLocalVariableDeclaration(BackendParser.LocalVariableDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#returnStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStatement(BackendParser.ReturnStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment(BackendParser.AssignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#methodCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodCall(BackendParser.MethodCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#arguments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArguments(BackendParser.ArgumentsContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(BackendParser.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#primary}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimary(BackendParser.PrimaryContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteral(BackendParser.LiteralContext ctx);
}