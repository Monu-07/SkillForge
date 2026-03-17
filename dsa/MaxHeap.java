package skillforge.dsa;

@SuppressWarnings("unchecked")
public class MaxHeap<T> {

    private Object[] heap;
    private double[] keys;
    private int size;
    private final int capacity;

    public MaxHeap(int capacity) {
        this.capacity = capacity;
        this.heap = new Object[capacity + 1];
        this.keys = new double[capacity + 1];
        this.size = 0;
    }

    public boolean insert(T item, double key) {
        if (size >= capacity) { System.out.println("  Heap is full."); return false; }
        size++;
        heap[size] = item;
        keys[size] = key;
        heapifyUp(size);
        return true;
    }

    public T extractMax() {
        if (isEmpty()) return null;
        T max = (T) heap[1];
        heap[1] = heap[size];
        keys[1] = keys[size];
        size--;
        if (size > 0) heapifyDown(1);
        return max;
    }

    public T peekMax() {
        return isEmpty() ? null : (T) heap[1];
    }

    private void heapifyUp(int i) {
        while (i > 1 && keys[i / 2] < keys[i]) {
            swap(i, i / 2);
            i = i / 2;
        }
    }

    private void heapifyDown(int i) {
        int largest = i, l = 2 * i, r = 2 * i + 1;
        if (l <= size && keys[l] > keys[largest]) largest = l;
        if (r <= size && keys[r] > keys[largest]) largest = r;
        if (largest != i) { swap(i, largest); heapifyDown(largest); }
    }

    private void swap(int i, int j) {
        Object to = heap[i]; heap[i] = heap[j]; heap[j] = to;
        double tk = keys[i]; keys[i] = keys[j]; keys[j] = tk;
    }

    public void display() {
        if (isEmpty()) { System.out.println("  Heap is empty."); return; }
        Object[] th = new Object[size + 1];
        double[] tk = new double[size + 1];
        System.arraycopy(heap, 1, th, 1, size);
        System.arraycopy(keys, 1, tk, 1, size);
        int saved = size, rank = 1;
        while (size > 0)
            System.out.println("  [" + rank++ + "] " + extractMax());
        System.arraycopy(th, 1, heap, 1, saved);
        System.arraycopy(tk, 1, keys, 1, saved);
        size = saved;
        for (int i = size / 2; i >= 1; i--) heapifyDown(i);
    }

    public boolean isEmpty() { return size == 0; }
    public int getSize() { return size; }
}
