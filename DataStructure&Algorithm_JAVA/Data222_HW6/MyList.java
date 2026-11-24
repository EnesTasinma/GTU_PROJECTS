// Custom implementation of a dynamically resizing array list.
public class MyList<E> {
    // Internal array to store the elements.
    private E[] elements;
    // Current number of elements in the list.
    private int size;
    // Default initial capacity of the list.
    private static final int DEFAULT_CAPACITY = 10;

    // Constructor to initialize the list with default capacity.
    @SuppressWarnings("unchecked")
    public MyList() {
        this.elements = (E[]) new Object[DEFAULT_CAPACITY];
        this.size = 0;
    }

    // Adds an element to the end of the list.
    public void add(E element) {
        // Ensure there is enough capacity to add the new element.
        ensureCapacity(size + 1);
        // Add the element and increase the size counter.
        elements[size++] = element;
    }

    // Returns the element at the specified index.
    public E get(int index) {
        // Check if the index is within bounds.
        checkIndex(index);
        return elements[index];
    }

    // Removes the element at the specified index.
    public void remove(int index) {
        // Check if the index is within bounds.
        checkIndex(index);
        // Calculate the number of elements to shift.
        int numMoved = size - index - 1;
        // Shift elements to the left to fill the gap.
        if (numMoved > 0) {
            System.arraycopy(elements, index + 1, elements, index, numMoved);
        }
        // Null out the last element to prevent memory leaks.
        elements[--size] = null;
    }

    // Returns the current number of elements in the list.
    public int size() {
        return size;
    }

    // Checks if the list is empty.
    public boolean isEmpty() {
        return size == 0;
    }

    // Ensures the internal array has enough capacity for a given minimum capacity.
    private void ensureCapacity(int minCapacity) {
        // Check if resizing is necessary.
        if (minCapacity > elements.length) {
            // Double the current capacity or use the minimum required.
            int newCapacity = elements.length * 2;
            if (newCapacity < minCapacity) {
                newCapacity = minCapacity;
            }
            // Create a new array with the increased capacity.
            @SuppressWarnings("unchecked")
            E[] newElements = (E[]) new Object[newCapacity];
            // Copy existing elements to the new array.
            System.arraycopy(elements, 0, newElements, 0, size);
            elements = newElements;
        }
    }

    // Validates if the given index is within the valid range.
    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }

    // Returns a string representation of the list.
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        // Append each element to the string builder.
        for (int i = 0; i < size; i++) {
            sb.append(elements[i]);
            // Add a comma between elements, except after the last one.
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
