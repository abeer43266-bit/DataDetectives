package datadetectives.mission4;

public class ArrayStack {
    private int[] items;
    private int top;

    public ArrayStack() {
        items = new int[10];
        top = -1;
    }

    public void push(int value) {
        if (isFull()) {
            grow();
        }
        items[++top] = value;
    }

    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("stack is empty");
        }
        return items[top--];
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("stack is empty");
        }
        return items[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == items.length - 1;
    }

    public int size() {
        return top + 1;
    }

    private void grow() {
        int[] bigger = new int[items.length * 2];

        for (int i = 0; i <= top; i++) {
            bigger[i] = items[i];
        }

        items = bigger;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[");
        for (int i = 0; i <= top; i++) {
            if (i > 0) {
                result.append(", ");
            }
            result.append(items[i]);
        }
        result.append("]");
        return result.toString();
    }
}
