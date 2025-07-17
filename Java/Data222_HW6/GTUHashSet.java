// Custom hash set implementation without using java.util.Iterator.
public class GTUHashSet<E> {
    // Placeholder object to represent the presence of an element in the set.
    private static final Object WORD = new Object();
    // Internal map used to store the set elements.
    private GTUHashMap<E, Object> map;

    // Constructor to initialize the set.
    public GTUHashSet() {
        this.map = new GTUHashMap<>();
    }

    // Adds an element to the set.
    public void add(E element) {
        map.put(element, WORD);
    }

    // Removes an element from the set.
    public void remove(E element) {
        map.remove(element);
    }

    // Checks if the set contains a specific element.
    public boolean contains(E element) {
        return map.containsKey(element);
    }

    // Returns the number of elements in the set.
    public int size() {
        return map.size();
    }

    // Checks if the set is empty.
    public boolean isEmpty() {
        return map.size() == 0;
    }

    // Returns a string representation of the set.
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        boolean first = true;
        // Iterate over each element to build the string.
        GTUHashSetIterator<E> iterator = this.iterator();
        while (iterator.hasNext()) {
            if (!first) {
                sb.append(", ");
            }
            sb.append(iterator.next());
            first = false;
        }
        sb.append("}");
        return sb.toString();
    }

    // Returns a custom iterator for the set.
    public GTUHashSetIterator<E> iterator() {
        return new GTUHashSetIterator<>(map);
    }

    // Adds all elements from another set to this set.
    public void addAll(GTUHashSet<E> otherSet) {
        GTUHashSetIterator<E> iterator = otherSet.iterator();
        while (iterator.hasNext()) {
            add(iterator.next());
        }
    }

    // Prints the internal statistics of the underlying hash map.
    public void printStats() {
        map.printStats();
    }

    // Custom iterator class for GTUHashSet.
    public static class GTUHashSetIterator<E> {
        private int index = 0;
        private Entry<E, Object>[] table;
        private int currentSize;
        private int returnedCount = 0;

        // Constructor to initialize the iterator.
        @SuppressWarnings("unchecked")
        public GTUHashSetIterator(GTUHashMap<E, Object> map) {
            this.table = map.getTable();
            this.currentSize = map.size();
        }

        // Checks if there are more elements to iterate over.
        public boolean hasNext() {
            // Stop if all elements have been returned.
            if (returnedCount >= currentSize) {
                return false;
            }

            // Skip over empty or deleted entries.
            while (index < table.length) {
                if (table[index] != null && !table[index].isDeleted) {
                    return true;
                }
                index++;
            }
            return false;
        }

        // Returns the next element in the iteration.
        public E next() {
            // Find the next valid element.
            while (index < table.length) {
                Entry<E, Object> entry = table[index++];
                if (entry != null && !entry.isDeleted) {
                    returnedCount++;
                    return entry.key;
                }
            }
            return null; // Should not reach here if hasNext() is used correctly.
        }
    }
}
