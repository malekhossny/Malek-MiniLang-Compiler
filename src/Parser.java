
import java.util.ArrayList;
import java.util.List;

public class Parser {

    private final List<Token> tokens;
    private int pos = 0;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    // Return the current token.
    private Token current() {
        return tokens.get(pos);
    }

    // Look at the next token without consuming it.
    private Token lookAhead() {
        if (pos + 1 >= tokens.size()) {
            return tokens.get(tokens.size() - 1);
        }
        return tokens.get(pos + 1);
    }

    // Check and consume a token if it matches.
    private boolean match(TokenType type) {
        if (current().type == type) {
            pos++;
            return true;
        }
        return false;
    }

    // Require a specific token.
    private Token consume(TokenType type, String message) {
        if (current().type == type) {
            return tokens.get(pos++);
        }
        error(message);
        return null;
    }

    // Report a syntax error.
    private void error(String message) {
        Token token = current();

        throw new RuntimeException(
            "Syntax error at " + token.line + ":" +
            token.column + ": " + message
        );
    }

    // Require the end of a statement.
    private void consumeLineEnd() {
        if (match(TokenType.NEWLINE)) {
            return;
        }

        if (current().type != TokenType.EOF) {
            error("Expected a new line.");
        }
    }

    // Parse a block of statements.
    private List<Stmt> parseBlock(boolean stopAtElse) {

        List<Stmt> statements = new ArrayList<>();

        while (current().type != TokenType.EOF &&
               current().type != TokenType.END &&
               !(stopAtElse && current().type == TokenType.ELSE)) {

            // Ignore empty lines.
            if (match(TokenType.NEWLINE)) {
                continue;
            }

            statements.add(parseStatement());
        }

        return statements;
    }

    // Parse one statement.
    private Stmt parseStatement() {

        // LET declaration.
        if (match(TokenType.LET)) {

            Token name = consume(
                TokenType.ID,
                "Expected a variable name after LET."
            );

            consume(
                TokenType.EQUALS,
                "Expected '=' after variable name."
            );

            Expr value = parseExpression();

            consumeLineEnd();

            return Stmt.let(name.text, value);
        }

        // PRINT statement.
        if (match(TokenType.PRINT)) {

            Expr value = parseExpression();

            consumeLineEnd();

            return Stmt.print(value);
        }

        // IF statement.
        if (match(TokenType.IF)) {

            Expr condition = parseCondition();

            consume(
                TokenType.NEWLINE,
                "Expected a new line after IF condition."
            );

            List<Stmt> body = parseBlock(true);

            List<Stmt> elseBody = new ArrayList<>();

            if (match(TokenType.ELSE)) {

                consume(
                    TokenType.NEWLINE,
                    "Expected a new line after ELSE."
                );

                elseBody = parseBlock(false);
            }

            consume(
                TokenType.END,
                "Expected END to close IF statement."
            );

            consumeLineEnd();

            return Stmt.ifStmt(condition, body, elseBody);
        }

        // WHILE statement.
        if (match(TokenType.WHILE)) {

            Expr condition = parseCondition();

            consume(
                TokenType.NEWLINE,
                "Expected a new line after WHILE condition."
            );

            List<Stmt> body = parseBlock(false);

            consume(
                TokenType.END,
                "Expected END to close WHILE statement."
            );

            consumeLineEnd();

            return Stmt.whileStmt(condition, body);
        }

        // Variable assignment.
        if (current().type == TokenType.ID) {

            Token name = consume(
                TokenType.ID,
                "Expected a variable name."
            );

            consume(
                TokenType.EQUALS,
                "Expected '=' in assignment."
            );

            Expr value = parseExpression();

            consumeLineEnd();

            return Stmt.assign(name.text, value);
        }

        error("Unexpected token: " + current().text);
        return null;
    }

    // Parse comparison conditions.
    private Expr parseCondition() {

        Expr left = parseExpression();

        TokenType operator = current().type;

        if (operator == TokenType.EQEQ ||
            operator == TokenType.NEQ ||
            operator == TokenType.LT ||
            operator == TokenType.LTE ||
            operator == TokenType.GT ||
            operator == TokenType.GTE) {

            String op = current().text;
            pos++;

            Expr right = parseExpression();

            return Expr.binary(op, left, right);
        }

        error("Expected a comparison operator.");
        return null;
    }

    // Parse addition and subtraction.
    private Expr parseExpression() {

        Expr expr = parseTerm();

        while (current().type == TokenType.PLUS ||
               current().type == TokenType.MINUS) {

            String operator = current().text;
            pos++;

            Expr right = parseTerm();

            expr = Expr.binary(operator, expr, right);
        }

        return expr;
    }

    // Parse multiplication and division.
    private Expr parseTerm() {

        Expr expr = parseFactor();

        while (current().type == TokenType.STAR ||
               current().type == TokenType.SLASH) {

            String operator = current().text;
            pos++;

            Expr right = parseFactor();

            expr = Expr.binary(operator, expr, right);
        }

        return expr;
    }

    // Parse numbers, variables, and parentheses.
    private Expr parseFactor() {

        // Number.
        if (current().type == TokenType.NUMBER) {

            Token number = current();
            pos++;

            return Expr.number(number.text);
        }

        // Variable name.
        if (current().type == TokenType.ID) {

            Token name = current();
            pos++;

            return Expr.name(name.text);
        }

        // Parenthesized expression.
        if (match(TokenType.LPAREN)) {

            Expr expr = parseExpression();

            consume(
                TokenType.RPAREN,
                "Expected ')' after expression."
            );

            return expr;
        }

        error("Expected a number, variable, or expression.");
        return null;
    }

    // Parse the complete MiniLang program.
    public List<Stmt> parseProgram() {

        List<Stmt> program = parseBlock(false);

        consume(
            TokenType.EOF,
            "Unexpected tokens after program."
        );

        return program;
    }
}
