
package datadetectives.mission3;

public class StatementQueue {
    private StatementNode front;
    private StatementNode rear;

    public StatementQueue() {
        front = null;
        rear = null;
    }

    public void enqueue(Statement statement) {
        StatementNode newNode = new StatementNode(statement);

        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.setNext(newNode);
            rear = newNode;
        }
    }

    public Statement dequeue() {
        if (front == null) {
            return null;
        }

        Statement removed = front.getData();
        front = front.getNext();

        if (front == null) {
            rear = null;
        }

        return removed;
    }

    public Statement peek() {
        if (front == null) {
            return null;
        }

        return front.getData();
    }

    public boolean isEmpty() {
        return front == null;
    }
}

