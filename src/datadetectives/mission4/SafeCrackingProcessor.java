package datadetectives.mission4;

public class SafeCrackingProcessor {

    public int processLocks(String[] lockExpressions) {
        if (lockExpressions == null) {
            throw new IllegalArgumentException("locks are missing");
        }

        ExpressionConverter converter = new ExpressionConverter();
        ExpressionEvaluator evaluator = new ExpressionEvaluator();
        long safeCode = 0;

        for (int i = 0; i < lockExpressions.length; i++) {
            String expression = lockExpressions[i];

            try {
                String postfix = converter.infixToPostfix(expression);

                if (i == 0) {
                    System.out.println("First formula: " + expression);
                    System.out.println("Postfix: " + postfix);
                    evaluator.printStackTrace(postfix);
                }

                int result = evaluator.evaluatePostfix(postfix);
                safeCode += result;

                System.out.println(expression + " => "
                        + postfix + " = " + result);

            } catch (IllegalArgumentException ex) {
                System.out.println(expression + " => TRAP ("
                        + ex.getMessage() + ")");
            }
        }

        if (safeCode > Integer.MAX_VALUE || safeCode < Integer.MIN_VALUE) {
            throw new IllegalArgumentException("safe code is out of range");
        }

        System.out.println("CLUE 4 = " + safeCode);
        return (int) safeCode;
    }
}