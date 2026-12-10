
package datadetectives.mission3;


public class StatementNode {
    

    Statement data;
    StatementNode next;

    public StatementNode(Statement data) {
        this.data = data;
        this.next = null;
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
}

    

