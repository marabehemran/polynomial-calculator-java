package testfinal2;

public class LinkedList {
    private Node head;

    public int size() {
        int count = 0;
        for (Node cur = this.head; cur != null; cur = cur.getNext()) {
            ++count;
        }
        return count;
    }

    public boolean addFirst(Term data) {
        this.head = new Node(data, this.head);
        return true;
    }

    public boolean addLast(Term data) {
        if (this.head == null) {
            this.head = new Node(data);
            return true;
        }
        Node cur = this.head;
        while (cur.getNext() != null) {
            cur = cur.getNext();
        }
        cur.setNext(new Node(data));
        return true;
    }

    public boolean addByIndex(Term data, int index) {
        if (index < 0 || index > this.size()) {
            return false;
        }
        if (index == 0) {
            return this.addFirst(data);
        }
        Node cur = this.head;
        for (int i = 1; i < index; ++i) {
            cur = cur.getNext();
        }
        cur.setNext(new Node(data, cur.getNext()));
        return true;
    }

    public Term get(int index) {
        if (index < 0 || index >= this.size()) {
            return null;
        }
        Node cur = this.head;
        for (int i = 0; i < index; ++i) {
            cur = cur.getNext();
        }
        return cur.getData();
    }

    public Term removeByIndex(int index) {
        if (index < 0 || index >= this.size()) {
            return null;
        }
        if (index == 0) {
            Term removed = this.head.getData();
            this.head = this.head.getNext();
            return removed;
        }
        Node cur = this.head;
        for (int i = 1; i < index; ++i) {
            cur = cur.getNext();
        }
        Term removed = cur.getNext().getData();
        cur.setNext(cur.getNext().getNext());
        return removed;
    }
}
