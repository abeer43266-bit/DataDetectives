package datadetectives.mission4;

public class ExpressionEvaluator {

    public int evaluatePostfix(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            throw new IllegalArgumentException("missing operand");
        }

        String[] tokens = expression.trim().split("\\s+");
        ArrayStack values = new ArrayStack();

        for (String token : tokens) {
            if (isIntegerToken(token)) {
                try {
                    values.push(Integer.parseInt(token));
                } catch (NumberFormatException ex) {
                    throw new IllegalArgumentException("integer is out of range");
                }

            } else if (isOperator(token)) {
                if (values.size() < 2) {
                    throw new IllegalArgumentException("missing operand");
                }

                int right = values.pop();
                int left = values.pop();
                values.push(apply(token.charAt(0), left, right));

            } else {
                throw new IllegalArgumentException("invalid postfix token: " + token);
            }
        }

        if (values.size() != 1) {
            throw new IllegalArgumentException("invalid expression");
        }

        return values.pop();
    }

    public void printStackTrace(String postfixExpression) {
        System.out.println("Postfix evaluation trace:");

        String[] tokens = postfixExpression.trim().split("\\s+");
        ArrayStack values = new ArrayStack();

        for (String token : tokens) {
            if (isIntegerToken(token)) {
                int value = Integer.parseInt(token);
                values.push(value);
                System.out.println(token + ": push " + value
                        + " -> " + values);

            } else if (isOperator(token)) {
                if (values.size() < 2) {
                    throw new IllegalArgumentException("missing operand");
                }

                int right = values.pop();
                int left = values.pop();
                int result = apply(token.charAt(0), left, right);
                values.push(result);

                System.out.println(token + ": " + left + " " + token + " "
                        + right + " = " + result + " -> " + values);

            } else {
                throw new IllegalArgumentException("invalid postfix token: " + token);
            }
        }

        if (values.size() != 1) {
            throw new IllegalArgumentException("invalid expression");
        }

        System.out.println("Final result: " + values.peek());
    }

    private int apply(char operator, int left, int right) {
        long result;

        switch (operator) {
            case '+':
                result = (long) left + right;
                break;

            case '-':
                result = (long) left - right;
                break;

            case '*':
                result = (long) left * right;
                break;

            case '/':
                if (right == 0) {
                    throw new IllegalArgumentException("division by zero");
                }
                result = (long) left / right;
                break;

            case '^':
                if (right < 0) {
                    throw new IllegalArgumentException("negative exponent");
                }

                double power = Math.pow(left, right);
                if (Double.isInfinite(power)
                        || power > Integer.MAX_VALUE
                        || power < Integer.MIN_VALUE) {
                    throw new IllegalArgumentException("result is out of range");
                }
                result = (long) power;
                break;

            case '>':
                
                result = Math.abs((long) left - right);
                break;

            default:
                throw new IllegalArgumentException("unknown operator: " + operator);
        }

        if (result > Integer.MAX_VALUE || result < Integer.MIN_VALUE) {
            throw new IllegalArgumentException("result is out of range");
        }

        return (int) result;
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
}