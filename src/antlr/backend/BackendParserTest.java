
package antlr.backend;

import org.antlr.v4.runtime.*;
import java.nio.file.*;

public class BackendParserTest {

    public static void main(String[] args) throws Exception {

        String[] files = {
                "test_files/Product.java",
                "test_files/ProductController.java"
        };

        for (String file : files) {

            System.out.println("\n==============================");
            System.out.println("Testing: " + file);
            System.out.println("==============================");

            CharStream input =
                    CharStreams.fromPath(Paths.get(file));

            BackendLexer lexer = new BackendLexer(input);

            CommonTokenStream tokens =
                    new CommonTokenStream(lexer);

            BackendParser parser =
                    new BackendParser(tokens);

            parser.removeErrorListeners();

            parser.addErrorListener(new BaseErrorListener() {

                @Override
                public void syntaxError(
                        Recognizer<?, ?> recognizer,
                        Object offendingSymbol,
                        int line,
                        int charPositionInLine,
                        String msg,
                        RecognitionException e) {

                    System.out.println(
                            "Syntax Error at line " + line
                                    + ": " + msg
                    );
                }
            });

            parser.compilationUnit();

            if (parser.getNumberOfSyntaxErrors() == 0) {
                System.out.println("Parsing Successful!");
            } else {
                System.out.println("Parsing Failed!");
            }
        }
        System.out.println("\n===== Testing Invalid Java Code =====");

        String invalidCode =
                "public class Test { private double price }";

        BackendLexer invalidLexer =
                new BackendLexer(CharStreams.fromString(invalidCode));

        BackendParser invalidParser =
                new BackendParser(new CommonTokenStream(invalidLexer));

        invalidParser.compilationUnit();

        if (invalidParser.getNumberOfSyntaxErrors() > 0) {
            System.out.println("Invalid code detected successfully!");
        } else {
            System.out.println("Error: Invalid code was accepted!");
        }
    }

}
