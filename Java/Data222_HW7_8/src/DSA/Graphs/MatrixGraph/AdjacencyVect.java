package DSA.Graphs.MatrixGraph;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Represents a boolean-based adjacency vector for a single vertex in a graph.
 * Implements the Collection interface with a fixed size determined at construction.
 * Each index represents a possible neighbor; a value of true indicates adjacency.
 */
public class AdjacencyVect implements Collection<Integer> {
    private final boolean[] adjacency;
    private int count;

    /**
     * Constructs an empty adjacency vector of given size.
     * Time Complexity: O(1)
     * @param size number of possible vertices (vector length)
     */
    public AdjacencyVect(int size) {
        this.adjacency = new boolean[size];
        this.count = 0;
    }

    /**
     * Adds an edge to the specified index (if not already present).
     * Time Complexity: O(1)
     * @param index vertex index to mark as connected
     * @return true if connection was added
     */
    @Override
    public boolean add(Integer index) {
        if (index < 0 || index >= adjacency.length)
            throw new IndexOutOfBoundsException();

        if (!adjacency[index]) {
            adjacency[index] = true;
            count++;
            return true;
        }
        return false;
    }

    /**
     * Removes an edge to the specified index.
     * Time Complexity: O(1)
     * @param o the index to remove
     * @return true if it was connected and removed
     */
    @Override
    public boolean remove(Object o) {
        if (!(o instanceof Integer)) return false;
        int index = (Integer) o;
        if (index < 0 || index >= adjacency.length) return false;

        if (adjacency[index]) {
            adjacency[index] = false;
            count--;
            return true;
        }
        return false;
    }

    /**
     * Checks if a connection exists to the specified index.
     * Time Complexity: O(1)
     * @param o the index to check
     * @return true if connected
     */
    @Override
    public boolean contains(Object o) {
        if (!(o instanceof Integer)) return false;
        int index = (Integer) o;
        if (index < 0 || index >= adjacency.length) return false;
        return adjacency[index];
    }

    /**
     * Returns an iterator over the connected indices (i.e., true values).
     * Time Complexity (amortized): O(1) per element
     * @return iterator over neighbor indices
     */
    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<>() {
            int current = 0;

            @Override
            public boolean hasNext() {
                while (current < adjacency.length && !adjacency[current]) {
                    current++;
                }
                return current < adjacency.length;
            }

            @Override
            public Integer next() {
                if (!hasNext()) throw new NoSuchElementException();
                return current++;
            }
        };
    }

    /**
     * Time Complexity: O(1)
     * @return number of connected vertices
     */
    @Override
    public int size() {
        return count;
    }

    /**
     * Time Complexity: O(1)
     * @return true if no vertices are connected
     */
    @Override
    public boolean isEmpty() {
        return count == 0;
    }

    /**
     * Clears all connections in the vector.
     * Time Complexity: O(n), where n is vector size
     */
    @Override
    public void clear() {
        for (int i = 0; i < adjacency.length; i++) {
            adjacency[i] = false;
        }
        count = 0;
    }

    /**
     * Checks if this adjacency vector contains all elements of given collection.
     * Time Complexity: O(k), where k is size of c
     * @param c collection of indices to check
     * @return true if all are contained
     */
    @Override
    public boolean containsAll(Collection<?> c) {
        for (Object o : c) {
            if (!contains(o)) return false;
        }
        return true;
    }

    /**
     * Adds all indices from the given collection.
     * Time Complexity: O(k), where k is size of c
     * @param c collection of indices to add
     * @return true if at least one addition occurred
     */
    @Override
    public boolean addAll(Collection<? extends Integer> c) {
        boolean modified = false;
        for (Integer i : c) {
            modified |= add(i);
        }
        return modified;
    }

    /**
     * Removes all indices that are in the given collection.
     * Time Complexity: O(k), where k is size of c
     * @param c collection of indices to remove
     * @return true if any removal occurred
     */
    @Override
    public boolean removeAll(Collection<?> c) {
        boolean modified = false;
        for (Object o : c) {
            modified |= remove(o);
        }
        return modified;
    }

    /**
     * Retains only the elements that are also in the given collection.
     * Time Complexity: O(n), where n is vector size
     * @param c collection of indices to retain
     * @return true if any element was removed
     */
    @Override
    public boolean retainAll(Collection<?> c) {
        boolean modified = false;
        for (int i = 0; i < adjacency.length; i++) {
            if (adjacency[i] && !c.contains(i)) {
                adjacency[i] = false;
                count--;
                modified = true;
            }
        }
        return modified;
    }

    /**
     * Returns an array containing all connected indices.
     * Time Complexity: O(n), where n is vector size
     * @return Object array of connected indices
     */
    @Override
    public Object[] toArray() {
        Object[] result = new Object[count];
        int idx = 0;
        for (int i = 0; i < adjacency.length; i++) {
            if (adjacency[i]) {
                result[idx++] = i;
            }
        }
        return result;
    }

    /**
     * Returns an array containing all connected indices, cast to array type.
     * Time Complexity: O(n), where n is vector size
     * @param a the array into which the elements are to be stored
     * @param <T> the component type of the array
     * @return an array containing the connected indices
     */
    @Override
    @SuppressWarnings("unchecked")
    public <T> T[] toArray(T[] a) {
        int i = 0;
        int actualSize = size();

        T[] result = a.length >= actualSize ? a :
            (T[]) java.lang.reflect.Array.newInstance(a.getClass().getComponentType(), actualSize);

        for (int j = 0; j < adjacency.length; j++) {
            if (adjacency[j]) {
                result[i++] = (T) Integer.valueOf(j);
            }
        }

        if (result.length > actualSize) {
            result[actualSize] = null;
        }

        return result;
    }

    /**
     * Returns a string representation of the adjacency vector.
     * 1 for connected, 0 for not connected.
     * Time Complexity: O(n)
     * @return space-separated string of 0s and 1s
    
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (boolean connected : adjacency) {
            sb.append(connected ? "1 " : "0 ");
        }
        return sb.toString().trim();
    }
}
