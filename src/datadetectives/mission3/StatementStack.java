
package datadetectives.mission3;

public class StatementStack {
    
    private StatementNode top;

    public StatementStack() {
        top = null;
    }

    public void push(Statement statement) {
        StatementNode newNode = new StatementNode(statement);
        newNode.setNext(top);
        top = newNode;
    }

    public Statement pop() {
        if (top == null) {
            return null;
        }

        Statement removed = top.getData();
        top = top.getNext();

        return removed;
    }

    public Statement peek() {
        if (top == null) {
            return null;
        }

        return top.getData();
    }

    public boolean isEmpty() {
        return top == null;
    }
}

