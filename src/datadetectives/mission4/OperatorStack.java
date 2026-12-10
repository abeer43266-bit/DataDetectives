package datadetectives.mission4;

public class OperatorStack {
    private char[] items;
    private int top;

    public OperatorStack() {
        items = new char[10];
        top = -1;
    }

    public void push(char value) {
        if (isFull()) {
            grow();
        }
        items[++top] = value;
    }

    public char pop() {
        if (isEmpty()) {
            throw new IllegalStateException("operator stack is empty");
        }
        return items[top--];
    }

    public char peek() {
        if (isEmpty()) {
            throw new IllegalStateException("operator stack is empty");
        }
        return items[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == items.length - 1;
    }

    private void grow() {
        char[] bigger = new char[items.length * 2];

        for (int i = 0; i <= top; i++) {
            bigger[i] = items[i];
        }

        items = bigger;
    }
} 