import java.io.Serializable;

public class Node implements Serializable {
    public String questionOrAnswer;
    public Node yes;
    public Node no;

    public Node(String data) {
        this.questionOrAnswer = data;
        this.yes = null;
        this.no = null;
    }
}