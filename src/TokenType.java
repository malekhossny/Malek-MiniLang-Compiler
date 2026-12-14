public enum TokenType {

    // Keywords
    LET,
    PRINT,
    IF,
    ELSE,
    WHILE,
    END,

    // Identifiers and numbers
    ID,
    NUMBER,

    // Assignment
    EQUALS,

    // Arithmetic operators
    PLUS,
    MINUS,
    STAR,
    SLASH,

    // Comparison operators
    EQEQ,
    NEQ,
    LT,
    LTE,
    GT,
    GTE,

    // Parentheses
    LPAREN,
    RPAREN,

    // Special tokens
    NEWLINE,
    EOF
}