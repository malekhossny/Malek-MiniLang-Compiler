
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Program {

    public static void main(String[] args) {

        try {

            // Check command-line arguments.
            if (args.length != 1) {
                System.out.println(
                    "Usage: java Program <filename.mini>"
                );
                return;
            }

            // Read MiniLang source code.
            String source = Files.readString(Path.of(args[0]));

            // Stage 1: Lexer.
            Lexer lexer = new Lexer(source);
            List<Token> tokens = lexer.scan();

            // Stage 2: Parser.
            Parser parser = new Parser(tokens);
            List<Stmt> ast = parser.parseProgram();

            // Stage 3: Semantic Analyzer.
            SemanticAnalyzer analyzer = new SemanticAnalyzer();
            analyzer.analyze(ast);

            // Stage 4: Code Generator.
            CodeGenerator generator = new CodeGenerator();
            String javaCode = generator.generate(ast);

            // Save generated Java code.
            Files.writeString(
                Path.of("GeneratedProgram.java"),
                javaCode
            );

            System.out.println(
                "Compilation successful!"
            );

            System.out.println(
                "Generated file: GeneratedProgram.java"
            );

        } catch (Exception e) {

            System.out.println("Compilation failed!");
            System.out.println(e.getMessage());

        }
    }
}

