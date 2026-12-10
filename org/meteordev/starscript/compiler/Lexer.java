/*
 * Decompiled with CFR 0.152.
 */
package org.meteordev.starscript.compiler;

import org.meteordev.starscript.compiler.Token;

public class Lexer {
    public Token token;
    public String lexeme;
    public int line = 1;
    public int character = -1;
    public char ch;
    private final String source;
    private final StringBuilder stringBuilder = new StringBuilder();
    public int start;
    public int current;
    private int expressionDepth;

    public Lexer(String source) {
        this.source = source;
    }

    public void next() {
        this.start = this.current;
        if (this.isAtEnd()) {
            this.createToken(Token.EOF);
            return;
        }
        if (this.expressionDepth > 0) {
            this.skipWhitespace();
            if (this.isAtEnd()) {
                this.createToken(Token.EOF);
                return;
            }
            char c = this.advance();
            if (this.isDigit(c) || c == '-' && this.isDigit(this.peek())) {
                this.number();
            } else if (this.isAlpha(c)) {
                this.identifier();
            } else {
                switch (c) {
                    case '\"': 
                    case '\'': {
                        this.string(c);
                        break;
                    }
                    case '=': {
                        if (this.match('=')) {
                            this.createToken(Token.EqualEqual);
                            break;
                        }
                        this.unexpected();
                        break;
                    }
                    case '!': {
                        this.createToken(this.match('=') ? Token.BangEqual : Token.Bang);
                        break;
                    }
                    case '>': {
                        if (this.match('=')) {
                            this.createToken(Token.GreaterEqual);
                            break;
                        }
                        if (this.match('>')) {
                            this.createToken(this.match('>') ? Token.TripleGreater : Token.DoubleGreater);
                            break;
                        }
                        this.createToken(Token.Greater);
                        break;
                    }
                    case '<': {
                        if (this.match('=')) {
                            this.createToken(Token.LessEqual);
                            break;
                        }
                        if (this.match('<')) {
                            this.createToken(Token.DoubleLess);
                            break;
                        }
                        this.createToken(Token.Less);
                        break;
                    }
                    case '+': {
                        this.createToken(Token.Plus);
                        break;
                    }
                    case '-': {
                        this.createToken(Token.Minus);
                        break;
                    }
                    case '*': {
                        this.createToken(Token.Star);
                        break;
                    }
                    case '/': {
                        this.createToken(Token.Slash);
                        break;
                    }
                    case '%': {
                        this.createToken(Token.Percentage);
                        break;
                    }
                    case '^': {
                        this.createToken(this.match('^') ? Token.DoubleUpArrow : Token.UpArrow);
                        break;
                    }
                    case '.': {
                        this.createToken(Token.Dot);
                        break;
                    }
                    case ',': {
                        this.createToken(Token.Comma);
                        break;
                    }
                    case '?': {
                        this.createToken(Token.QuestionMark);
                        break;
                    }
                    case ':': {
                        this.createToken(Token.Colon);
                        break;
                    }
                    case '(': {
                        this.createToken(Token.LeftParen);
                        break;
                    }
                    case ')': {
                        this.createToken(Token.RightParen);
                        break;
                    }
                    case '{': {
                        ++this.expressionDepth;
                        this.createToken(Token.LeftBrace);
                        break;
                    }
                    case '}': {
                        --this.expressionDepth;
                        this.createToken(Token.RightBrace);
                        break;
                    }
                    case '#': {
                        while (this.isDigit(this.peek())) {
                            this.advance();
                        }
                        this.createToken(Token.Section, this.source.substring(this.start + 1, this.current));
                        break;
                    }
                    case '&': {
                        this.createToken(Token.Ampersand);
                        break;
                    }
                    case '|': {
                        this.createToken(Token.VBar);
                        break;
                    }
                    case '~': {
                        this.createToken(Token.Tilde);
                        break;
                    }
                    default: {
                        this.unexpected();
                    }
                }
            }
        } else {
            char c = this.advance();
            if (c == '\n') {
                ++this.line;
            }
            if (this.canStartExpression(c, this.peek())) {
                ++this.expressionDepth;
                this.createToken(Token.LeftBrace);
            } else if (this.canStartSection(c, this.peek())) {
                while (this.isDigit(this.peek())) {
                    this.advance();
                }
                this.createToken(Token.Section, this.source.substring(this.start + 1, this.current));
            } else {
                while (!(this.isAtEnd() || this.canStartExpression(this.peek(), this.peekNext()) || this.canStartSection(this.peek(), this.peekNext()))) {
                    char advanced;
                    if (this.peek() == '\n') {
                        ++this.line;
                    }
                    if (((advanced = this.advance()) != '{' || this.peek() != '{') && (advanced != '#' || this.peek() != '#')) continue;
                    this.advance();
                }
                this.createToken(Token.String);
            }
        }
    }

    private void string(char delimiter) {
        this.stringBuilder.setLength(0);
        while (!this.isAtEnd()) {
            if (this.peek() == '\\') {
                this.advance();
                if (this.isAtEnd()) {
                    this.createToken(Token.Error, "Unterminated expression.");
                }
            } else {
                if (this.peek() == delimiter) break;
                if (this.peek() == '\n') {
                    ++this.line;
                }
            }
            this.stringBuilder.append(this.advance());
        }
        if (this.isAtEnd()) {
            this.createToken(Token.Error, "Unterminated expression.");
        } else {
            this.advance();
            this.createToken(Token.String, this.stringBuilder.toString());
        }
    }

    private void number() {
        while (this.isDigit(this.peek())) {
            this.advance();
        }
        if (this.peek() == '.' && this.isDigit(this.peekNext())) {
            this.advance();
            while (this.isDigit(this.peek())) {
                this.advance();
            }
        }
        this.createToken(Token.Number);
    }

    private void identifier() {
        while (!this.isAtEnd() && this.isAlphaNumeric(this.peek())) {
            this.advance();
        }
        this.createToken(Token.Identifier);
        switch (this.lexeme) {
            case "null": {
                this.token = Token.Null;
                break;
            }
            case "true": {
                this.token = Token.True;
                break;
            }
            case "false": {
                this.token = Token.False;
                break;
            }
            case "and": {
                this.token = Token.And;
                break;
            }
            case "or": {
                this.token = Token.Or;
            }
        }
    }

    private boolean canStartExpression(char c1, char c2) {
        return c1 == '{' && c2 != '{';
    }

    private boolean canStartSection(char c1, char c2) {
        return c1 == '#' && this.isDigit(c2);
    }

    private void skipWhitespace() {
        block4: while (true) {
            if (this.isAtEnd()) {
                return;
            }
            char c = this.peek();
            switch (c) {
                case '\t': 
                case '\r': 
                case ' ': {
                    this.advance();
                    continue block4;
                }
                case '\n': {
                    ++this.line;
                    this.advance();
                    continue block4;
                }
            }
            break;
        }
        this.start = this.current;
    }

    public boolean isInExpression() {
        return this.expressionDepth > 0;
    }

    private void unexpected() {
        this.createToken(Token.Error, "Unexpected character.");
    }

    private void createToken(Token token, String lexeme) {
        this.token = token;
        this.lexeme = lexeme;
    }

    private void createToken(Token token) {
        this.createToken(token, this.source.substring(this.start, this.current));
    }

    private boolean match(char expected) {
        if (this.isAtEnd()) {
            return false;
        }
        if (this.source.charAt(this.current) != expected) {
            return false;
        }
        this.advance();
        return true;
    }

    private char advance() {
        ++this.character;
        this.ch = this.source.charAt(this.current++);
        return this.ch;
    }

    private char peek() {
        if (this.isAtEnd()) {
            return '\u0000';
        }
        return this.source.charAt(this.current);
    }

    private char peekNext() {
        if (this.current + 1 >= this.source.length()) {
            return '\u0000';
        }
        return this.source.charAt(this.current + 1);
    }

    private boolean isAtEnd() {
        return this.current >= this.source.length();
    }

    private boolean isDigit(char c) {
        return c >= '0' && c <= '9';
    }

    private boolean isAlpha(char c) {
        return c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z' || c == '_';
    }

    private boolean isAlphaNumeric(char c) {
        return this.isAlpha(c) || this.isDigit(c);
    }
}

