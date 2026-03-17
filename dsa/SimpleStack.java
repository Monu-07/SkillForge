package skillforge.dsa;

public class SimpleStack<T> {

    private static class Node<T> {
        T data;
        Node<T> next;
        Node(T data) { this.data = data; }
    }

    private Node<T> top;
    private int size;

    public void push(T item) {
        Node<T> node = new Node<>(item);
        node.next = top;
        top = node;
        size++;
    }

    public T pop() {
        if (isEmpty()) return null;
        T data = top.data;
        top = top.next;
        size--;
        return data;
    }

    public T peek() {
        return isEmpty() ? null : top.data;
    }

    public void display() {
        if (isEmpty()) { System.out.println("  Stack is empty."); return; }
        Node<T> curr = top;
        int i = 1;
        while (curr != null) {
            System.out.println("  [" + i++ + "] " + curr.data);
            curr = curr.next;
        }
    }

    public boolean isEmpty() { return top == null; }
    public int getSize() { return size; }
}
