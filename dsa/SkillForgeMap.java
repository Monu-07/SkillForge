package skillforge.dsa;

@SuppressWarnings("unchecked")
public class SkillForgeMap<K, V> {

    private static class Entry<K, V> {
        K key;
        V value;
        Entry<K, V> next;
        Entry(K key, V value) { this.key = key; this.value = value; }
    }

    private Object[] buckets;
    private int size;
    private int capacity;

    public SkillForgeMap() {
        this.capacity = 16;
        this.buckets = new Object[capacity];
    }

    private int hash(K key) {
        return Math.abs(key.hashCode()) % capacity;
    }

    public void put(K key, V value) {
        int idx = hash(key);
        Entry<K, V> curr = (Entry<K, V>) buckets[idx];
        while (curr != null) {
            if (curr.key.equals(key)) { curr.value = value; return; }
            curr = curr.next;
        }
        Entry<K, V> entry = new Entry<>(key, value);
        entry.next = (Entry<K, V>) buckets[idx];
        buckets[idx] = entry;
        size++;
    }

    public V get(K key) {
        Entry<K, V> curr = (Entry<K, V>) buckets[hash(key)];
        while (curr != null) {
            if (curr.key.equals(key)) return curr.value;
            curr = curr.next;
        }
        return null;
    }

    public boolean remove(K key) {
        int idx = hash(key);
        Entry<K, V> curr = (Entry<K, V>) buckets[idx], prev = null;
        while (curr != null) {
            if (curr.key.equals(key)) {
                if (prev == null) buckets[idx] = curr.next;
                else prev.next = curr.next;
                size--;
                return true;
            }
            prev = curr;
            curr = curr.next;
        }
        return false;
    }

    public void displayAll() {
        if (size == 0) { System.out.println("  No entries found."); return; }
        for (int i = 0; i < capacity; i++) {
            Entry<K, V> curr = (Entry<K, V>) buckets[i];
            while (curr != null) {
                System.out.println("  " + curr.value);
                curr = curr.next;
            }
        }
    }

    public int getSize() { return size; }
}
