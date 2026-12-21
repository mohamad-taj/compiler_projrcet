package ast.frontend;

import ast.base.ASTNode;

public class HtmlDocumentNode extends ASTNode {
    private String fileName;

    public HtmlDocumentNode(String fileName, int lineNumber) {
        super("HtmlDocument", lineNumber);
        this.fileName = fileName;
    }

    public String getFileName() {
        return fileName;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "|-- " + nodeName + " (" + fileName + ") [Line: " + lineNumber + "]");
        for (ASTNode child : children) {
            child.print(indent + "    ");
        }
    }
}