// Generic class representing a key-value pair for a hash table.
public class Entry<K, V> {
    
    // The key for this entry.
    public K key;
    
    // The value associated with the key.
    public V value;
    
    // Indicates if this entry has been logically deleted.
    public boolean isDeleted;

    // Constructor to initialize an entry with a given key and value.
    public Entry(K key, V value) {
        this.key = key;
        this.value = value;
        this.isDeleted = false;
    }

    // Returns a string representation of the entry in the form "key=value".
    @Override
    public String toString() {
        return key + "=" + value;
    }

    // Generates a hash code based on the key, for efficient lookup.
    @Override
    public int hashCode() {
        return key.hashCode();
    }

    // Checks if two entries are equal based on their keys.
    @Override
    public boolean equals(Object obj) {
        // Check if the current object is being compared to itself.
        if (this == obj) return true;
        
        // Ensure the other object is not null and is of the same class.
        if (obj == null || getClass() != obj.getClass()) return false;
        
        // Cast the other object to an Entry and compare the keys.
        Entry<?, ?> entry = (Entry<?, ?>) obj;
        return key.equals(entry.key);
    }
}
