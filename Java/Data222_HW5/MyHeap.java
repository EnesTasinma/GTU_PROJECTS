import java.util.ArrayList;

/**
 * A generic Min Heap implementation using an ArrayList.
 *
 * @param <T> The type of elements stored, must be comparable.
 */
public class MyHeap<T extends Comparable<T>> implements MyPriorityQueue<T> {
    private ArrayList<T> heap;

    /**
     * Constructs an empty heap.
     *
     * Time Complexity O(1)
     */
    public MyHeap() {
        heap = new ArrayList<>();
    }

    /**
     * Adds an element to the heap.
     *
     * @param t The element to add.
     * Time Complexity O(log n) – due to heapify up
     */
    @Override
    public void add(T t) {
        heap.add(t);
        heapifyUp(heap.size() - 1);
    }

    /**
     * Removes and returns the minimum element (root) of the heap.
     *
     * Time Complexity O(log n) – due to heapify down
     * @return The minimum element, or null if empty.
     */
    @Override
    public T poll() {
        if (isEmpty()) {
            return null;
        }
        T root = heap.get(0);
        T last = heap.remove(heap.size() - 1);
        if (!isEmpty()) {
            heap.set(0, last);
            heapifyDown(0);
        }
        return root;
    }

    /**
     * Checks if the heap is empty.
     * Time Complexity O(1)
     * @return True if heap is empty, false otherwise.
     */
    @Override
    public Boolean isEmpty() {
        return heap.isEmpty();
    }


    /**
    * Restores the heap property by shifting the element at the given index up.
    * Used after insertion of a new element.
    * Time Complexity O(log n)
    * @param index The index of the newly added element.
    */
    private void heapifyUp(int index) {
        while (index > 0) {
            int parentIdx = (index - 1) / 2;
            if (heap.get(index).compareTo(heap.get(parentIdx)) < 0) {
                swap(index, parentIdx);
                index = parentIdx;
            } else {
                break;
            }
        }
    }

    /**
    * Restores the heap property by shifting the element at the given index down.
    * Used after removal of the root element.
    *
    * Time Complexity O(log n)
    *
    * @param index The index of the element to sift down (usually root).
    */
    private void heapifyDown(int index) {
        int leftChild, rightChild, smallest, size = heap.size();
        while ((leftChild = 2 * index + 1) < size) {
            rightChild = leftChild + 1;
            smallest = leftChild;

            if (rightChild < size && heap.get(rightChild).compareTo(heap.get(leftChild)) < 0) {
                smallest = rightChild;
            }

            if (heap.get(index).compareTo(heap.get(smallest)) > 0) {
                swap(index, smallest);
                index = smallest;
            } else {
                break;
            }
        }
    }

    /**
    * Swaps two elements in the heap at the given indices.
    * Time Complexity O(1)
    *
    * @param i Index of the first element.
    * @param j Index of the second element.
    */
    private void swap(int i, int j) {
        T temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }
}
