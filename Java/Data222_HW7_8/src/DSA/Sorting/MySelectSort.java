package DSA.Sorting;

import java.util.Comparator;

/**
 * MySelectSort implements the selection sort algorithm as a subclass of GTUSorter.
 * It repeatedly selects the minimum element and moves it to the beginning.
 *
 * Average/Worst-case Time Complexity: O(n^2)
 * Space Complexity: O(1) (in-place sort)
 */
public class MySelectSort extends GTUSorter {

    /**
     * Sorts the subarray arr[start...end-1] using selection sort.
     *
     * 
     * Time Complexity: O(n^2)
     * Space Complexity: O(1)
     * @param arr the array to sort
     * @param start the starting index (inclusive)
     * @param end the ending index (exclusive)
     * @param comparator comparator to determine the order
     *
     */
    @Override
    protected <T> void sort(T[] arr, int start, int end, Comparator<T> comparator) {
        for (int i = start; i < end - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < end; j++) {
                if (comparator.compare(arr[j], arr[minIndex]) < 0) {
                    minIndex = j;
                }
            }

            if (minIndex != i) {
                T temp = arr[i];
                arr[i] = arr[minIndex];
                arr[minIndex] = temp;
            }
        }
    }
}
