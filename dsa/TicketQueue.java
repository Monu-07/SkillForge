package skillforge.dsa;

import skillforge.model.SupportTicket;

public class TicketQueue {

    private static class Node {
        SupportTicket ticket;
        Node next;
        Node(SupportTicket t) { this.ticket = t; }
    }

    private Node front, rear;
    private int size;

    public void enqueue(SupportTicket ticket) {
        Node node = new Node(ticket);
        if (rear == null) { front = rear = node; }
        else { rear.next = node; rear = node; }
        size++;
    }

    public SupportTicket dequeue() {
        if (isEmpty()) { System.out.println("  Queue is empty."); return null; }
        SupportTicket t = front.ticket;
        front = front.next;
        if (front == null) rear = null;
        size--;
        return t;
    }

    public void display() {
        if (isEmpty()) { System.out.println("  No tickets in queue."); return; }
        Node curr = front;
        int i = 1;
        while (curr != null) {
            System.out.println("  [" + i++ + "] " + curr.ticket);
            curr = curr.next;
        }
    }

    public boolean isEmpty() { return front == null; }
    public int getSize() { return size; }
}
