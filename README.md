# MiniLang Compiler

A simple compiler for **MiniLang**, a custom educational programming language, implemented in Java.

This project demonstrates the fundamental stages of compiler construction, including lexical analysis, syntax analysis, semantic analysis, and code generation. It translates MiniLang source code into Java source code, which can then be compiled and executed using the Java Development Kit (JDK).

## Project Overview

MiniLang is a simple programming language that supports:

- Variable declaration and assignment.
- Arithmetic expressions.
- Output using `PRINT`.
- Conditional statements using `IF` and `ELSE`.
- Loops using `WHILE`.
- Comparison operators.
- Comments using `#`.

## Compiler Architecture

The compiler follows a four-stage architecture:

```text
        MiniLang Source Code
                 |
                 v
               Lexer
                 |
                 v
            List<Token>
                 |
                 v
               Parser
                 |
                 v
             AST (Stmt)
                 |
                 v
         Semantic Analyzer
                 |
                 v
           Code Generator
                 |
                 v
          Generated Java Code
                 |
                 v
              javac
                 |
                 v
          Executable Java Program
```

### 1. Lexer (Lexical Analysis)

Reads the MiniLang source code character by character and converts it into a list of tokens.

### 2. Parser (Syntax Analysis)

Receives the tokens and checks whether they follow the MiniLang grammar. It constructs an Abstract Syntax Tree (AST).

### 3. Semantic Analyzer

Checks the semantic correctness of the program, including:

- Variables must be declared before use.
- Duplicate variable declarations are not allowed.

### 4. Code Generator

Converts the AST into equivalent Java source code.

## Project Structure

```text
Malek-MiniLang-Compiler/
│
├── src/
│   ├── TokenType.java
│   ├── Token.java
│   ├── Lexer.java
│   ├── Expr.java
│   ├── Stmt.java
│   ├── Parser.java
│   ├── SemanticAnalyzer.java
│   ├── CodeGenerator.java
│   └── Program.java
│
└── README.md
```

## Language Features

| Feature | Syntax |
|---|---|
| Variable declaration | `LET x = 10` |
| Assignment | `x = 20` |
| Output | `PRINT x` |
| Addition | `+` |
| Subtraction | `-` |
| Multiplication | `*` |
| Division | `/` |
| Equal | `==` |
| Not equal | `!=` |
| Less than | `<` |
| Less than or equal | `<=` |
| Greater than | `>` |
| Greater than or equal | `>=` |
| Conditional | `IF ... ELSE ... END` |
| Loop | `WHILE ... END` |
| Comments | `# comment` |

## Requirements

- Java Development Kit (JDK) 11 or later.
- Terminal or command-line interface.

## How to Compile

Clone the repository:

```bash
git clone https://github.com/YOUR-USERNAME/Malek-MiniLang-Compiler.git
```

Navigate to the project directory:

```bash
cd Malek-MiniLang-Compiler
```

Compile the compiler:

```bash
javac src/*.java
```

## How to Run

Create a MiniLang source file, for example `program.mini`:

```text
LET x = 10
LET y = 5
PRINT x + y * 2
```

Run the compiler:

```bash
java -cp src Program program.mini
```

The compiler generates:

```text
GeneratedProgram.java
```

Compile the generated Java file:

```bash
javac GeneratedProgram.java
```

Execute the generated program:

```bash
java GeneratedProgram
```

Expected output:

```text
20
```

## Technologies Used

- Java
- Object-Oriented Programming
- Data Structures (`List`, `ArrayList`, `Set`, `HashSet`)
- Compiler Design Concepts
- Abstract Syntax Trees (AST)

## Author

**Malek**

## License

This project is developed for educational purposes as part of a Compiler Design assignment.
