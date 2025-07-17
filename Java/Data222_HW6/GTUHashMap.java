// Custom hash map implementation using quadratic probing for collision resolution.
public class GTUHashMap<K, V> {
    // Initial capacity of the hash table.
    private static final int INITIAL_CAPACITY = 16;
    // Load factor threshold for rehashing.
    private static final double LOAD_FACTOR = 0.5;
    // Array to store the hash table entries.
    private Entry<K, V>[] table;
    // Current number of key-value pairs in the hash map.
    private int size;
    // Current capacity of the hash table.
    private int capacity;

    // Counter for tracking the number of collisions.
    private int collisionCount = 0;
    // Approximate memory usage for the hash map.
    private int memoryUsage = 0;
    // Counter for tracking the number of rehash operations.
    private int rehashCount = 0;

    // Constructor to initialize the hash table with default capacity.
    @SuppressWarnings("unchecked")
    public GTUHashMap() {
        this.capacity = INITIAL_CAPACITY;
        this.table = (Entry<K, V>[]) new Entry[capacity];
        this.size = 0;
    }

    // Generates a hash code for the given key, ensuring it is within the table's capacity.
    private int hash(K key) {
        return Math.abs(key.hashCode()) % capacity;
    }

    // Implements quadratic probing for collision resolution.
    private int probe(int index, int i) {
        // Quadratic probing: c1 * i^2 + c2 * i
        int c1 = 1;
        int c2 = 3;
        return (index + c1 * i + c2 * i * i) % capacity;
    }

    // Inserts a key-value pair into the hash map.
    public void put(K key, V value) {
        // Rehash if the load factor threshold is exceeded.
        if (size >= capacity * LOAD_FACTOR) {
            rehash();
        }
    
        int index = hash(key);
        int i = 0;
        boolean isNewEntry = true;
    
        // Search for an empty or deleted slot using quadratic probing.
        while (true) {
            int probeIndex = probe(index, i);
            Entry<K, V> entry = table[probeIndex];
    
            // If an empty or deleted slot is found, insert the new entry.
            if (entry == null || entry.isDeleted) {
                table[probeIndex] = new Entry<>(key, value);
                size++;
                if (isNewEntry) {
                    memoryUsage += estimateEntrySize(key, value);
                }
                return;
            }
    
            // If the key already exists, update its value.
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
    
            // Increment collision count for each failed attempt to find a free slot.
            if (isNewEntry) {
                collisionCount++;
                isNewEntry = false;
            }
    
            i++;
        }
    }
    
    // Retrieves the value associated with the given key.
    public V get(K key) {
        int index = hash(key);
        int i = 0;

        // Search for the key using quadratic probing.
        while (i < capacity) {
            int probeIndex = probe(index, i);
            Entry<K, V> entry = table[probeIndex];

            // Return null if the key is not found.
            if (entry == null) return null;
            // Return the value if the key is found and not deleted.
            if (!entry.isDeleted && entry.key.equals(key)) return entry.value;

            i++;
        }

        // Return null if the key is not present.
        return null;
    }

    // Removes the key-value pair associated with the given key.
    public void remove(K key) {
        int index = hash(key);
        int i = 0;
    
        // Search for the key using quadratic probing.
        while (i < capacity) {
            int probeIndex = probe(index, i);
            Entry<K, V> entry = table[probeIndex];
    
            // Return if the key is not present.
            if (entry == null) return;
            // Mark the entry as deleted if the key is found.
            if (!entry.isDeleted && entry.key.equals(key)) {
                entry.isDeleted = true;
                size--;
                memoryUsage -= estimateEntrySize(entry.key, entry.value);
                return;
            }
    
            i++;
        }
    }
    
    // Checks if the given key is present in the hash map.
    public boolean containsKey(K key) {
        return get(key) != null;
    }

    // Returns the number of key-value pairs in the hash map.
    public int size() {
        return size;
    }

    // Resizes the hash table when the load factor threshold is exceeded.
    @SuppressWarnings("unchecked")
    private void rehash() {
        int newCapacity = nextPrime(capacity * 2);
        Entry<K, V>[] oldTable = table;

        // Reset table properties for the new capacity.
        capacity = newCapacity;
        table = (Entry<K, V>[]) new Entry[capacity];
        size = 0;
        collisionCount = 0;
        memoryUsage = 0;
        rehashCount++;

        // Reinsert all non-deleted entries from the old table.
        for (Entry<K, V> entry : oldTable) {
            if (entry != null && !entry.isDeleted) {
                put(entry.key, entry.value);
            }
        }
    }

    // Finds the next prime number greater than the given number.
    private int nextPrime(int num) {
        while (!isPrime(num)) {
            num++;
        }
        return num;
    }

    // Checks if the given number is prime.
    private boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    // Returns a string representation of the hash map.
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        boolean first = true;
        for (Entry<K, V> entry : table) {
            if (entry != null && !entry.isDeleted) {
                if (!first) {
                    sb.append(", ");
                }
                sb.append(entry.key).append("=").append(entry.value);
                first = false;
            }
        }
        sb.append("]");
        return sb.toString();
    }

    // Estimates the memory usage for a single entry.
    private int estimateEntrySize(K key, V value) {
        int objectHeader = 16;
        int referenceSize = 8;
        int entrySize = objectHeader + referenceSize * 3; // Entry object + key + value + boolean
        int keySize = key.toString().length() * 2;
        int valueSize = value.toString().length() * 2;
        return entrySize + keySize + valueSize;
    }

    // Prints statistics about the hash map.
    public void printStats() {
        System.out.println("Collisions: " + collisionCount);
        System.out.println("Memory Usage (approx): " + memoryUsage + " bytes");
        System.out.println("Rehash Count: " + rehashCount);
    }

    // Returns the internal table for inspection.
    public Entry<K, V>[] getTable(){
        return this.table;
    }
}
