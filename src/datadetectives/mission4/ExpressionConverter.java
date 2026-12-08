package datadetectives.mission4;

public class ExpressionConverter {

    public String infixToPostfix(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            throw new IllegalArgumentException("missing operand");
        }

        String[] tokens = expression.trim().split("\\s+");
        StringBuilder output = new StringBuilder();
        OperatorStack operators = new OperatorStack();
        boolean expectOperand = true;

        for (String token : tokens) {
            if (isIntegerToken(token)) {
                if (!expectOperand) {
                    throw new IllegalArgumentException("missing operator");
                }

                try {
                    Integer.parseInt(token);
                } catch (NumberFormatException ex) {
                    throw new IllegalArgumentException("integer is out of range");
                }

                append(output, token);
                expectOperand = false;

            } else if (token.equals("(")) {
                if (!expectOperand) {
                    throw new IllegalArgumentException("missing operator before (");
                }
                operators.push('(');
                expectOperand = true;

            } else if (token.equals(")")) {
                if (expectOperand) {
                    throw new IllegalArgumentException("missing operand before )");
                }

                boolean foundOpeningParenthesis = false;

                while (!operators.isEmpty()) {
                    char top = operators.pop();

                    if (top == '(') {
                        foundOpeningParenthesis = true;
                        break;
                    }

                    append(output, Character.toString(top));
                }

                if (!foundOpeningParenthesis) {
                    throw new IllegalArgumentException("unbalanced parentheses");
                }

                expectOperand = false;

            } else if (isOperator(token)) {
                if (expectOperand) {
                    throw new IllegalArgumentException("missing operand before " + token);
                }

                char current = token.charAt(0);

                while (!operators.isEmpty() && operators.peek() != '(') {
                    char top = operators.peek();

                    boolean higherPrecedence =
                            precedence(top) > precedence(current);

                    boolean samePrecedenceAndLeftAssociative =
                            precedence(top) == precedence(current)
                                    && current != '^';

                    if (higherPrecedence || samePrecedenceAndLeftAssociative) {
                        append(output, Character.toString(operators.pop()));
                    } else {
                        break;
                    }
                }

                operators.push(current);
                expectOperand = true;

            } else {
                throw new IllegalArgumentException("unknown token: " + token);
            }
        }

        if (expectOperand) {
            throw new IllegalArgumentException("missing operand at end");
        }

        while (!operators.isEmpty()) {
            char operator = operators.pop();

            if (operator == '(') {
                throw new IllegalArgumentException("unbalanced parentheses");
            }

            append(output, Character.toString(operator));
        }

        return output.toString();
    }

    private boolean isOperator(String token) {
        return token.length() == 1
                && "+-*/^>".indexOf(token.charAt(0)) >= 0;
    }

    private boolean isIntegerToken(String token) {
        if (token == null || token.isEmpty()) {
            return false;
        }

        int start = token.charAt(0) == '-' ? 1 : 0;
        if (start == token.length()) {
            return false;
        }

        for (int i = start; i < token.length(); i++) {
            if (!Character.isDigit(token.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    private int precedence(char operator) {
        if (operator == '^') {
            return 3;
        }
        if (operator == '*' || operator == '/') {
            return 2;
        }

        
        return 1;
    }

    private void append(StringBuilder output, String token) {
        if (output.length() > 0) {
            output.append(' ');
        }
        output.append(token);
    }
} 