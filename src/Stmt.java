
import java.util.List;

public class Stmt {

    enum Type {
        LET,
        ASSIGN,
        PRINT,
        IF,
        WHILE
    }

    Type type;

    String name;
    Expr expr;

    Expr condition;
    List<Stmt> body;
    List<Stmt> elseBody;

    private Stmt(Type type, String name, Expr expr,
                 Expr condition, List<Stmt> body,
                 List<Stmt> elseBody) {

        this.type = type;
        this.name = name;
        this.expr = expr;
        this.condition = condition;
        this.body = body;
        this.elseBody = elseBody;
    }

    // Variable declaration.
    public static Stmt let(String name, Expr expr) {
        return new Stmt(Type.LET, name, expr, null, null, null);
    }

    // Variable assignment.
    public static Stmt assign(String name, Expr expr) {
        return new Stmt(Type.ASSIGN, name, expr, null, null, null);
    }

    // Print statement.
    public static Stmt print(Expr expr) {
        return new Stmt(Type.PRINT, null, expr, null, null, null);
    }

    // If statement.
    public static Stmt ifStmt(Expr condition,
                              List<Stmt> body,
                              List<Stmt> elseBody) {

        return new Stmt(Type.IF, null, null,
                        condition, body, elseBody);
    }

    // While statement.
    public static Stmt whileStmt(Expr condition,
                                 List<Stmt> body) {

        return new Stmt(Type.WHILE, null, null,
                        condition, body, null);
    }
}
