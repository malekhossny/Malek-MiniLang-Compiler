
import java.util.ArrayList;
import java.util.List;

public class Lexer {

    private final String source;
    private final List<Token> tokens = new ArrayList<>();

    private int pos = 0;
    private int line = 1;
    private int column = 1;

    public Lexer(String source) {
        // Normalize Windows and old-style line endings.
        this.source = source.replace("\r\n", "\n").replace('\r', '\n');
    }

    // Return the current character.
    private char current() {
        if (pos >= source.length()) {
            return '\0';
        }
        return source.charAt(pos);
    }

    // Return the next character without consuming it.
    private char peek() {
        if (pos + 1 >= source.length()) {
            return '\0';
        }
        return source.charAt(pos + 1);
    }

    // Consume the current character and update its location.
    private char advance() {
        char c = current();

        if (pos < source.length()) {
            pos++;

            if (c == '\n') {
                line++;
                column = 1;
            } else {
                column++;
            }
        }

        return c;
    }

    // Add a token to the token list.
    private void add(TokenType type, String text,
                     int tokenLine, int tokenColumn) {
        tokens.add(new Token(type, text, tokenLine, tokenColumn));
    }

    // Report a lexical error.
    private void error(String message) {
        throw new RuntimeException(
            "Lexical error at " + line + ":" + column + ": " + message
        );
    }

    private boolean isLetter(char c) {
        return Character.isLetter(c) || c == '_';
    }

    private boolean isDigit(char c) {
        return c >= '0' && c <= '9';
    }

    // Recognize keywords and identifiers.
    private void scanIdentifier() {
        int start = pos;
        int startLine = line;
        int startColumn = column;

        while (isLetter(current()) || isDigit(current())) {
            advance();
        }

        String text = source.substring(start, pos);

        TokenType type;

        switch (text) {
            case "LET":
                type = TokenType.LET;
                break;
            case "PRINT":
                type = TokenType.PRINT;
                break;
            case "IF":
                type = TokenType.IF;
                break;
            case "ELSE":
                type = TokenType.ELSE;
                break;
            case "WHILE":
                type = TokenType.WHILE;
                break;
            case "END":
                type = TokenType.END;
                break;
            default:
                type = TokenType.ID;
        }

        add(type, text, startLine, startColumn);
    }

    // Recognize integer numbers.
    private void scanNumber() {
        int start = pos;
        int startLine = line;
        int startColumn = column;

        while (isDigit(current())) {
            advance();
        }

        String text = source.substring(start, pos);

        add(TokenType.NUMBER, text, startLine, startColumn);
    }

    // Read the complete source code and generate tokens.
    public List<Token> scan() {

        while (pos < source.length()) {

            char c = current();

            int startLine = line;
            int startColumn = column;

            // Ignore spaces and tabs.
            if (c == ' ' || c == '\t' || c == '\f') {
                advance();
                continue;
            }

            // Recognize newlines.
            if (c == '\n') {
                advance();
                add(TokenType.NEWLINE, "\n", startLine, startColumn);
                continue;
            }

            // Ignore comments starting with #.
            if (c == '#') {
                while (current() != '\n' && current() != '\0') {
                    advance();
                }
                continue;
            }

            // Recognize identifiers and keywords.
            if (isLetter(c)) {
                scanIdentifier();
                continue;
            }

            // Recognize integer numbers.
            if (isDigit(c)) {
                scanNumber();
                continue;
            }

            // Recognize operators and parentheses.
            switch (c) {

                case '=':
                    advance();
                    if (current() == '=') {
                        advance();
                        add(TokenType.EQEQ, "==", startLine, startColumn);
                    } else {
                        add(TokenType.EQUALS, "=", startLine, startColumn);
                    }
                    break;

                case '!':
                    advance();
                    if (current() == '=') {
                        advance();
                        add(TokenType.NEQ, "!=", startLine, startColumn);
                    } else {
                        error("Expected '=' after '!'");
                    }
                    break;

                case '<':
                    advance();
                    if (current() == '=') {
                        advance();
                        add(TokenType.LTE, "<=", startLine, startColumn);
                    } else {
                        add(TokenType.LT, "<", startLine, startColumn);
                    }
                    break;

                case '>':
                    advance();
                    if (current() == '=') {
                        advance();
                        add(TokenType.GTE, ">=", startLine, startColumn);
                    } else {
                        add(TokenType.GT, ">", startLine, startColumn);
                    }
                    break;

                case '+':
                    advance();
                    add(TokenType.PLUS, "+", startLine, startColumn);
                    break;

                case '-':
                    advance();
                    add(TokenType.MINUS, "-", startLine, startColumn);
                    break;

                case '*':
                    advance();
                    add(TokenType.STAR, "*", startLine, startColumn);
                    break;

                case '/':
                    advance();
                    add(TokenType.SLASH, "/", startLine, startColumn);
                    break;

                case '(':
                    advance();
                    add(TokenType.LPAREN, "(", startLine, startColumn);
                    break;

                case ')':
                    advance();
                    add(TokenType.RPAREN, ")", startLine, startColumn);
                    break;

                default:
                    error("Unexpected character: '" + c + "'");
            }
        }

        // Add the EOF token at the end.
        add(TokenType.EOF, "", line, column);

        return tokens;
    }
}
