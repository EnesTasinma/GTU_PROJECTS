/**
 * A simple priority queue interface for generic types.
 *
 * @param <T> The type of elements stored, must be comparable.
 */
public interface MyPriorityQueue<T extends Comparable<T>> {
    void add(T t);
    T poll();
    Boolean isEmpty();
}
