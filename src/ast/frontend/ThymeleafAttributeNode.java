package ast.frontend;

import ast.base.ASTNode;

public class ThymeleafAttributeNode extends ASTNode {
    private String name;
    private String expression;

    public ThymeleafAttributeNode(String name, String expression, int lineNumber) {
        super("ThymeleafAttribute", lineNumber);
        this.name = name;
        this.expression = expression;
    }

    public String getName() {
        return name;
    }

    public String getExpression() {
        return expression;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "|-- " + nodeName + " " + name + "=\"" + expression + "\" [Line: " + lineNumber + "]");
        for (ASTNode child : children) {
            child.print(indent + "    ");
        }
    }
}