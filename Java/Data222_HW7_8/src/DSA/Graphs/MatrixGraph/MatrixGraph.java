package DSA.Graphs.MatrixGraph;

import DSA.Graphs.GTUGraph;

import java.util.Collection;
import java.util.Collections;

/**
 * MatrixGraph is an implementation of GTUGraph that uses an adjacency matrix
 * (backed by AdjacencyVect) to store undirected edge connections.
 */
public class MatrixGraph implements GTUGraph {
    private AdjacencyVect[] matrix;
    private int size;

    /**
     * Default constructor for an empty graph.
     * Time Complexity: O(1)
     */
    public MatrixGraph() {
        this(0);
    }

    /**
     * Constructs a graph with the specified number of vertices.
     * Time Complexity: O(n), where n is the size
     * @param size the number of vertices in the graph
     */
    public MatrixGraph(int size) {
        reset(size);
    }

    /**
     * Adds an undirected edge between v1 and v2.
     * Time Complexity: O(1)
     * @param v1 first vertex
     * @param v2 second vertex
     * @return true if the edge was successfully added
     
     */
    @Override
    public Boolean setEdge(int v1, int v2) {
        if (v1 < 0 || v2 < 0 || v1 >= size || v2 >= size)
            return false;

        matrix[v1].add(v2);
        matrix[v2].add(v1);
        return true;
    }

    /**
     * Checks whether an edge exists between v1 and v2.
     * Time Complexity: O(1)
     * @param v1 first vertex
     * @param v2 second vertex
     * @return true if the edge exists
     
     */
    @Override
    public Boolean getEdge(int v1, int v2) {
        if (v1 < 0 || v2 < 0 || v1 >= size || v2 >= size)
            return false;

        return matrix[v1].contains(v2);
    }

    /**
     * Returns a collection of neighbors of a given vertex.
     * Time Complexity: O(1) to return the collection (iteration O(k) where k is degree)
     * @param v the vertex
     * @return collection of neighbor indices
     
     */
    @Override
    public Collection<Integer> getNeighbors(int v) {
        if (v < 0 || v >= size)
            return Collections.emptyList();

        return matrix[v];
    }

    /**
     * Returns the number of vertices in the graph.
     * Time Complexity: O(1)
     * @return vertex count
     
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Resets the graph to a new size, clearing all edges.
     * Time Complexity: O(n), where n is newSize
     * @param newSize the new size of the graph
     
     */
    @Override
    public void reset(int newSize) {
        size = newSize;
        matrix = new AdjacencyVect[size];
        for (int i = 0; i < size; i++) {
            matrix[i] = new AdjacencyVect(size);
        }
    }
}
