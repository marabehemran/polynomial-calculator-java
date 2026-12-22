package testfinal2;

public class Node {
    private Term data;
    private Node next;

    public Node(Term data) {
        this.data = data;
    }

    public Node(Term data, Node next) {
        this.data = data;
        this.next = next;
    }

    public Term getData() {
        return this.data;
    }

    public void setData(Term data) {
        this.data = data;
    }

    public Node getNext() {
        return this.next;
    }

    public void setNext(Node next) {
        this.next = next;
    }
}
