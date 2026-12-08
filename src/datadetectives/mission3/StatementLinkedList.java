
package datadetectives.mission3;

public class StatementLinkedList {

    private StatementNode head;

    public StatementLinkedList() {
        head = null;
    }

    public void add(Statement statement) {
        StatementNode newNode = new StatementNode(statement);

        if (head == null) {
            head = newNode;
            return;
        }

        StatementNode current = head;

        while (current.getNext() != null) {
            current = current.getNext();
        }

        current.setNext(newNode);
    }

    public void display() {
        StatementNode current = head;

        if (current == null) {
            System.out.println("The list is empty.");
            return;
        }

        while (current != null) {
            System.out.println(current.getData());
            current = current.getNext();
        }
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int size() {
        int count = 0;
        StatementNode current = head;

        while (current != null) {
            count++;
            current = current.getNext();
        }

        return count;
    }
}

