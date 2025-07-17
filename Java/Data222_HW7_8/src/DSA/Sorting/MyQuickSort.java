package DSA.Sorting;

import java.util.Comparator;
import java.util.Random;

/**
 * MyQuickSort implements the quicksort algorithm with optional hybrid behavior.
 * If a partition is smaller than a given threshold, a secondary sorter is used.
 * Uses random pivot selection to improve average performance.
 * 
 * Average Time Complexity: O(n log n)
 * Worst-Case Time Complexity: O(n^2) (if poor pivot choices)
 */
public class MyQuickSort extends GTUSorter {
    private final GTUSorter smallSorter;
    private final int threshold;
    private final Random rand;

    /**
     * Default constructor for pure quicksort (no hybrid behavior).
     * Time Complexity: O(1)
     */
    public MyQuickSort() {
        this.smallSorter = null;
        this.threshold = -1;
        this.rand = new Random();
    }

    /**
     * Hybrid constructor. Uses the provided sorter when partition size ≤ threshold.
     * Time Complexity: O(1)
     * @param smallSorter fallback sorter for small partitions
     * @param threshold maximum size for using fallback sorter
     
     */
    public MyQuickSort(GTUSorter smallSorter, int threshold) {
        this.smallSorter = smallSorter;
        this.threshold = threshold;
        this.rand = new Random();
    }

    /**
     * Sorts an array using quicksort (with optional hybrid sorter).
     * Time Complexity: Average O(n log n), Worst O(n^2)
     * @param arr array to be sorted
     * @param start inclusive starting index
     * @param end exclusive ending index
     * @param comparator comparator to determine order
     */
    @Override
    protected <T> void sort(T[] arr, int start, int end, Comparator<T> comparator) {
        if (end - start <= 1) return;

        // Use smallSorter for small partitions if defined
        if (smallSorter != null && (end - start) <= threshold) {
            smallSorter.sort(arr, start, end, comparator);
            return;
        }

        int pivotIndex = start + rand.nextInt(end - start);
        T pivot = arr[pivotIndex];

        // Move pivot to end temporarily
        swap(arr, pivotIndex, end - 1);

        int i = start;
        for (int j = start; j < end - 1; j++) {
            if (comparator.compare(arr[j], pivot) <= 0) {
                swap(arr, i, j);
                i++;
            }
        }

        // Place pivot at its correct position
        swap(arr, i, end - 1);

        sort(arr, start, i, comparator);   // Left partition
        sort(arr, i + 1, end, comparator); // Right partition
    }

    /**
     * Swaps two elements in the array.
     * Time Complexity: O(1)
     * @param arr the array
     * @param i index of first element
     * @param j index of second element
     */
    private <T> void swap(T[] arr, int i, int j) {
        T temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
