package ast.frontend;

import ast.base.ASTNode;
import java.util.LinkedHashMap;
import java.util.Map;

public class HtmlElementNode extends ASTNode {
    private String tagName;
    private String textContent;
    private Map<String, String> attributes;

    public HtmlElementNode(String tagName, int lineNumber) {
        super("HtmlElement", lineNumber);
        this.tagName = tagName;
        this.textContent = "";
        this.attributes = new LinkedHashMap<>();
    }

    public String getTagName() {
        return tagName;
    }

    public String getTextContent() {
        return textContent;
    }

    public void setTextContent(String textContent) {
        this.textContent = textContent;
    }

    public void addAttribute(String key, String value) {
        this.attributes.put(key, value);
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    @Override
    public void print(String indent) {
        String info = indent + "|-- " + nodeName + " <" + tagName + ">";
        if (!attributes.isEmpty()) {
            info += " " + attributes;
        }
        if (!textContent.isEmpty()) {
            info += " \"" + textContent + "\"";
        }
        info += " [Line: " + lineNumber + "]";
        System.out.println(info);
        for (ASTNode child : children) {
            child.print(indent + "    ");
        }
    }
}