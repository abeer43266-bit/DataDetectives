
package datadetectives.mission3;

public class Statement {
   
    private int id;
    private String text;

    public Statement(int id, String text) {
        this.id = id;
        this.text = text;
    }

    public int getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return "Statement ID: " + id + ", Text: " + text;
    }
}

    
