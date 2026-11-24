package Tests;

import DSA.Graphs.GTUGraph;
import DSA.Graphs.MatrixGraph.AdjacencyVect;
import DSA.Graphs.MatrixGraph.MatrixGraph;
import DSA.Sorting.*;
import java.util.Arrays;

/**
 * UnitTest class contains test cases for all implemented components:
 * - Sorting algorithms (Insertion, Selection, QuickSort, Hybrid)
 * - AdjacencyVect (custom collection)
 * - MatrixGraph (adjacency matrix graph)
 */
public class UnitTest {
    public static void main(String[] args) {
        testInsertSort();
        testSelectSort();
        testQuickSort();
        testHybridQuickSort();
        testAdjacencyVect();
        testMatrixGraph();
    }

    public static void testInsertSort() {
        System.out.println("Testing MyInsertSort...");
        Integer[] arr = {5, 2, 9, 1, 3};
        new MyInsertSort().sort(arr, Integer::compareTo);
        System.out.println("Sorted: " + Arrays.toString(arr));
        // Expected: [1, 2, 3, 5, 9]
    }

    public static void testSelectSort() {
        System.out.println("Testing MySelectSort...");
        Integer[] arr = {10, -1, 3, 7, 0};
        new MySelectSort().sort(arr, Integer::compareTo);
        System.out.println("Sorted: " + Arrays.toString(arr));
        // Expected: [-1, 0, 3, 7, 10]
    }

    public static void testQuickSort() {
        System.out.println("Testing MyQuickSort (no hybrid)...");
        Integer[] arr = {4, 8, 2, 6, 1, 9};
        new MyQuickSort().sort(arr, Integer::compareTo);
        System.out.println("Sorted: " + Arrays.toString(arr));
        // Expected: [1, 2, 4, 6, 8, 9]
    }

    public static void testHybridQuickSort() {
        System.out.println("Testing MyQuickSort with MyInsertSort hybrid...");
        Integer[] arr = {8, 5, 2, 9, 1, 3};
        new MyQuickSort(new MyInsertSort(), 3).sort(arr, Integer::compareTo);
        System.out.println("Sorted: " + Arrays.toString(arr));
        // Expected: [1, 2, 3, 5, 8, 9]
    }

    public static void testAdjacencyVect() {
        System.out.println("Testing AdjacencyVect...");
        AdjacencyVect vect = new AdjacencyVect(5);
        vect.add(0);
        vect.add(2);
        vect.add(4);
        vect.remove(2);

        System.out.print("Contains: ");
        for (int i : vect) {
            System.out.print(i + " ");
        }
        System.out.println(); // Expected: 0 4
    }

    public static void testMatrixGraph() {
        System.out.println("Testing MatrixGraph...");
        GTUGraph graph = new MatrixGraph(5);
        graph.setEdge(0, 1);
        graph.setEdge(0, 3);
        graph.setEdge(1, 2);

        System.out.print("Neighbors of 0: ");
        for (int neighbor : graph.getNeighbors(0)) {
            System.out.print(neighbor + " ");
        }
        System.out.println(); // Expected: 1 3

        System.out.println("Edge 0-1 exists: " + graph.getEdge(0, 1));  // true
        System.out.println("Edge 0-2 exists: " + graph.getEdge(0, 2));  // false
    }
}
