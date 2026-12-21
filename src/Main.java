import ast.frontend.CssRuleNode;
import ast.frontend.HtmlDocumentNode;
import ast.frontend.HtmlElementNode;
import ast.frontend.ThymeleafAttributeNode;

public class Main {
    public static void main(String[] args) {
        HtmlDocumentNode doc = new HtmlDocumentNode("products.html", 1);

        HtmlElementNode styleTag = new HtmlElementNode("style", 3);
        CssRuleNode cardRule = new CssRuleNode(".card", 4);
        cardRule.addDeclaration("padding", "12px");
        cardRule.addDeclaration("border", "1px solid #ccc");
        styleTag.addChild(cardRule);

        HtmlElementNode div = new HtmlElementNode("div", 8);
        div.addAttribute("class", "card");
        div.addChild(new ThymeleafAttributeNode("th:each", "product : ${products}", 8));

        HtmlElementNode h3 = new HtmlElementNode("h3", 9);
        h3.addChild(new ThymeleafAttributeNode("th:text", "${product.name}", 9));
        div.addChild(h3);

        doc.addChild(styleTag);
        doc.addChild(div);

        doc.printTree();
    }
}