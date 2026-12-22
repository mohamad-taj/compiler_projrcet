import antlr.frontend.FrontendLexer;
import antlr.frontend.FrontendParser;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FrontendParserTest {

    public static void main(String[] args) throws IOException {
        String[] files = {
                "test_files/products.html",
                "test_files/add-product.html",
                "test_files/product-details.html"
        };

        for (String filePath : files) {
            parseFile(filePath);
        }
    }

    private static void parseFile(String filePath) throws IOException {
        String content = Files.readString(Path.of(filePath));
        CharStream input = CharStreams.fromString(content);

        FrontendLexer lexer = new FrontendLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        FrontendParser parser = new FrontendParser(tokens);

        parser.removeErrorListeners();
        lexer.removeErrorListeners();

        final int[] errorCount = {0};
        BaseErrorListener errorListener = new BaseErrorListener() {
            @Override
            public void syntaxError(Recognizer<?, ?> recognizer,
                                    Object offendingSymbol,
                                    int line,
                                    int charPositionInLine,
                                    String msg,
                                    RecognitionException e) {
                errorCount[0]++;
                System.err.println("[ERROR] " + filePath + " -> line " + line + ":" + charPositionInLine + " : " + msg);
            }
        };

        lexer.addErrorListener(errorListener);
        parser.addErrorListener(errorListener);

        ParseTree tree = parser.document();
        System.out.println("[RESULT] " + filePath + " | errors: " + errorCount[0] + " | root: " + tree.getClass().getSimpleName());
    }
}