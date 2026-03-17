package skillforge.dsa;

public class MentorCircularQueue {

    private String[] mentors;
    private int front, rear, size, capacity;

    public MentorCircularQueue(int capacity) {
        this.capacity = capacity;
        this.mentors = new String[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    public boolean add(String name) {
        if (isFull()) { System.out.println("  Mentor queue is full."); return false; }
        rear = (rear + 1) % capacity;
        mentors[rear] = name;
        size++;
        return true;
    }

    public String assignNext() {
        if (isEmpty()) { System.out.println("  No mentors available."); return null; }
        String mentor = mentors[front];
        front = (front + 1) % capacity;
        size--;
        return mentor;
    }

    public void returnMentor(String name) {
        if (!isFull()) {
            rear = (rear + 1) % capacity;
            mentors[rear] = name;
            size++;
        }
    }

    public void display() {
        if (isEmpty()) { System.out.println("  No mentors in pool."); return; }
        for (int i = 0; i < size; i++) {
            int idx = (front + i) % capacity;
            System.out.println("  [" + (i + 1) + "] " + mentors[idx] + (i == 0 ? "  <- Next" : ""));
        }
    }

    public boolean isEmpty() { return size == 0; }
    public boolean isFull() { return size == capacity; }
    public int getSize() { return size; }
}
