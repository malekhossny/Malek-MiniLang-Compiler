
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SemanticAnalyzer {

    private final Set<String> declaredVariables = new HashSet<>();

    // Check whether an expression uses declared variables.
    private void checkExpr(Expr expr) {

        if (expr == null) {
            return;
        }

        switch (expr.type) {

            case NUMBER:
                // Numbers don't need semantic checking.
                break;

            case NAME:
                if (!declaredVariables.contains(expr.value)) {
                    throw new RuntimeException(
                        "Semantic error: Variable '" +
                        expr.value + "' is not declared."
                    );
                }
                break;

            case BINARY:
                checkExpr(expr.left);
                checkExpr(expr.right);
                break;
        }
    }

    // Check all statements.
    private void checkStatements(List<Stmt> statements) {

        for (Stmt stmt : statements) {

            switch (stmt.type) {

                case LET:

                    if (declaredVariables.contains(stmt.name)) {
                        throw new RuntimeException(
                            "Semantic error: Variable '" +
                            stmt.name + "' is already declared."
                        );
                    }

                    // Check the initial value before declaring the variable.
                    checkExpr(stmt.expr);

                    declaredVariables.add(stmt.name);
                    break;

                case ASSIGN:

                    if (!declaredVariables.contains(stmt.name)) {
                        throw new RuntimeException(
                            "Semantic error: Variable '" +
                            stmt.name + "' is not declared."
                        );
                    }

                    checkExpr(stmt.expr);
                    break;

                case PRINT:
                    checkExpr(stmt.expr);
                    break;

                case IF:

                    checkExpr(stmt.condition);

                    // Check IF body.
                    checkStatements(stmt.body);

                    // Check ELSE body.
                    checkStatements(stmt.elseBody);
                    break;

                case WHILE:

                    checkExpr(stmt.condition);

                    // Check WHILE body.
                    checkStatements(stmt.body);
                    break;
            }
        }
    }

    // Analyze the complete program.
    public void analyze(List<Stmt> program) {

        declaredVariables.clear();

        checkStatements(program);
    }
}
