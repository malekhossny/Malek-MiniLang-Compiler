
import java.util.List;

public class CodeGenerator {

    // Generate indentation.
    private String indent(int depth) {
        return "    ".repeat(depth);
    }

    // Convert an expression into Java code.
    private String expression(Expr expr) {

        switch (expr.type) {

            case NUMBER:
                return expr.value;

            case NAME:
                return expr.value;

            case BINARY:
                return "(" +
                    expression(expr.left) + " " +
                    expr.value + " " +
                    expression(expr.right) +
                    ")";

            default:
                throw new RuntimeException(
                    "Unknown expression type."
                );
        }
    }

    // Generate Java code for a list of statements.
    private void statements(List<Stmt> statements,
                            StringBuilder out,
                            int depth) {

        for (Stmt stmt : statements) {

            String spaces = indent(depth);

            switch (stmt.type) {

                case LET:
                    out.append(spaces)
                       .append("int ")
                       .append(stmt.name)
                       .append(" = ")
                       .append(expression(stmt.expr))
                       .append(";\n");
                    break;

                case ASSIGN:
                    out.append(spaces)
                       .append(stmt.name)
                       .append(" = ")
                       .append(expression(stmt.expr))
                       .append(";\n");
                    break;

                case PRINT:
                    out.append(spaces)
                       .append("System.out.println(")
                       .append(expression(stmt.expr))
                       .append(");\n");
                    break;

                case IF:

                    out.append(spaces)
                       .append("if (")
                       .append(expression(stmt.condition))
                       .append(") {\n");

                    statements(stmt.body, out, depth + 1);

                    if (stmt.elseBody != null &&
                        !stmt.elseBody.isEmpty()) {

                        out.append(spaces)
                           .append("} else {\n");

                        statements(stmt.elseBody, out, depth + 1);
                    }

                    out.append(spaces)
                       .append("}\n");

                    break;

                case WHILE:

                    out.append(spaces)
                       .append("while (")
                       .append(expression(stmt.condition))
                       .append(") {\n");

                    statements(stmt.body, out, depth + 1);

                    out.append(spaces)
                       .append("}\n");

                    break;
            }
        }
    }

    // Generate the complete Java program.
    public String generate(List<Stmt> program) {

        StringBuilder out = new StringBuilder();

        out.append("public class GeneratedProgram {\n");
        out.append("    public static void main(String[] args) {\n");

        statements(program, out, 2);

        out.append("    }\n");
        out.append("}\n");

        return out.toString();
    }
}
