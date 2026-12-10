package datadetectives.mission3;

public class StatementNode {

    Statement data;
    StatementNode next;
    StatementNode previous;

    public StatementNode(Statement data) {
        this.data = data;
        this.next = null;
        this.previous = null;
    }

    public Statement getData() {
        return data;
    }

    public StatementNode getNext() {
        return next;
    }

    public void setNext(StatementNode next) {
        this.next = next;
    }

    public StatementNode getPrevious() {
        return previous;
    }

    public void setPrevious(StatementNode previous) {
        this.previous = previous;
    }
}
