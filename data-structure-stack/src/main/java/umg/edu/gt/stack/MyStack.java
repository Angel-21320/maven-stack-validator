package umg.edu.gt.stack;

public class MyStack {

    private Node top;
    private Node bottom;
    private int count;

    public MyStack() {
        top = null;
        bottom = null;
        count = 0;
    }

    public void push(char data) {
        Node newNode = new Node(data);

        if (isEmpty()) {
            top = bottom = newNode;
        } else {
            newNode.next = top;
            top = newNode;
        }

        count++;
    }

    public char pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack vacío");
        }

        char data = top.data;
        top = top.next;
        count--;

        if (top == null) {
            bottom = null;
        }

        return data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int getCount() {
        return count;
    }

    public int getSize() {
        return count;
    }

    public int length() {
        return count;
    }

    public Node getNodeInit() {
        return bottom;
    }
}
