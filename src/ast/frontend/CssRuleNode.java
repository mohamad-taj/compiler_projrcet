package ast.frontend;

import ast.base.ASTNode;
import java.util.LinkedHashMap;
import java.util.Map;

public class CssRuleNode extends ASTNode {
    private String selector;
    private Map<String, String> declarations;

    public CssRuleNode(String selector, int lineNumber) {
        super("CssRule", lineNumber);
        this.selector = selector;
        this.declarations = new LinkedHashMap<>();
    }

    public String getSelector() {
        return selector;
    }

    public void addDeclaration(String property, String value) {
        this.declarations.put(property, value);
    }

    public Map<String, String> getDeclarations() {
        return declarations;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "|-- " + nodeName + " " + selector + " " + declarations + " [Line: " + lineNumber + "]");
        for (ASTNode child : children) {
            child.print(indent + "    ");
        }
    }
}