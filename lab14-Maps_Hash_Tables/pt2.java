import java.util.ArrayList;
import java.util.LinkedList;

// Use the same Entry<K, V> and MapADT<K, V> as in Project 1

// --- 4. Implementation: Separate Chaining Hash Map ---
// Time Complexity: get/put/remove are O(1) expected (Amortized)
class SeparateChainingMap<K, V> implements MapADT<K, V> {
    private ArrayList<LinkedList<Entry<K, V>>> table;
    private int size = 0;
    private final int N = 11; // Use a prime number for table capacity

    public SeparateChainingMap() {
        table = new ArrayList<>(N);
        for (int i = 0; i < N; i++) {
            table.add(new LinkedList<Entry<K, V>>());
        }
    }

    private int hash(K key) {
        return Math.abs(key.hashCode() % N);
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    // TODO: Complete this method (O(1) expected time)
    public V get(K key) {
        // 1. Calculate the hash index (bucket).
        int h = hash(key);
        LinkedList<Entry<K, V>> bucket = table.get(h);

        // 2. Search linearly within the bucket's linked list for the key.
        for (Entry<K, V> entry : bucket) {
            if (entry.getKey().equals(key)) return entry.getValue();
        }

        // 3. If key is not found in the bucket, return null.
        return null;
    }

    public V put(K key, V value) {
        int h = hash(key);
        LinkedList<Entry<K, V>> bucket = table.get(h);

        // Check if key already exists in the bucket
        for (Entry<K, V> entry : bucket) {
            if (entry.getKey().equals(key)) return entry.setValue(value);
        }

        // Key is new: add to the front of the list
        bucket.add(new Entry<>(key, value));
        size ++;
        return null;
      }

    public V remove(K key) {
        int h = hash(key);
        LinkedList<Entry<K, V>> bucket = table.get(h);

        Entry<K, V> toRemove = null;
        for (Entry<K, V> entry : bucket) {
            if (entry.getKey().equals(key)) {
                toRemove = entry;
                break;
            }
        }

        if (toRemove != null) {
            V oldValue = toRemove.getValue();
            bucket.remove(toRemove);
            size--;
            return oldValue;
        }
        return null;
    }

    // Main method
    public static void main(String[] args) {
        SeparateChainingMap<Integer, String> map = new SeparateChainingMap<>();

        System.out.println("--- Standard Ops ---");
        System.out.println("put(5, \"A\") -> Output: " + map.put(5, "A"));
        System.out.println("put(7, \"B\") -> Output: " + map.put(7, "B"));
        System.out.println("put(2, \"C\") -> Output: " + map.put(2, "C"));
        System.out.println("put(2, \"E\") -> Output: " + map.put(2, "E"));
        System.out.println("get(7)      -> Output: " + map.get(7));
        System.out.println("remove(5)   -> Output: " + map.remove(5));

        System.out.println("\n--- Collision Handling (Keys 1, 12, 23 all map to index 1) ---");
        System.out.println("put(1, \"One\")   -> Output: " + map.put(1, "One"));
        System.out.println("put(12, \"Twelve\") -> Output: " + map.put(12, "Twelve"));
        System.out.println("put(23, \"Twenty-Three\") -> Output: " + map.put(23, "Twenty-Three"));

        System.out.println("get(1)  -> Output: " + map.get(1));
        System.out.println("get(12) -> Output: " + map.get(12));
        System.out.println("get(23) -> Output: " + map.get(23));

        System.out.println("remove(12) -> Output: " + map.remove(12));
        System.out.println("get(12)    -> Output: " + map.get(12));
    }
}
