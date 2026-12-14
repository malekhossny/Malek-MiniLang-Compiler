
public class Expr {

    enum Type {
        NUMBER,
        NAME,
        BINARY
    }

    Type type;
    String value;
    Expr left;
    Expr right;

    private Expr(Type type, String value, Expr left, Expr right) {
        this.type = type;
        this.value = value;
        this.left = left;
        this.right = right;
    }

    // Create a number expression.
    public static Expr number(String value) {
        return new Expr(Type.NUMBER, value, null, null);
    }

    // Create a variable expression.
    public static Expr name(String value) {
        return new Expr(Type.NAME, value, null, null);
    }

    // Create a binary expression.
    public static Expr binary(String operator, Expr left, Expr right) {
        return new Expr(Type.BINARY, operator, left, right);
    }
}
