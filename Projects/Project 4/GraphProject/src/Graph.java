package GraphProject.src;

import java.util.List;

/** *****************************************
 * @Author      : Ali Azhari
 * @Created On  : Sun December, 01 2026
 * @File        : Graph.java
 * @Description : Defines the contract for
 *                implementing a graph.
 * *****************************************/

/**
 * Graph interface presents the contract for creating a graph class.
 *
 * @param <V> The data type of the vertices in the graph.
 */
public interface Graph <V> {
    /**
     * Method that retrieves the size of the graph.
     *
     * @return an integer representing the number of vertices.
     */
    public int getSize();

    /**
     * Method that retrieves all vertices from the graph.
     *
     * @return a list containing all vertices.
     */
    public List<V> getVertices();

    /**
     * Method that retrieves a vertex using its index.
     *
     * @param index The index of the vertex to retrieve.
     * @return the vertex at the specified index.
     */
    public V getVertex(int index);

    /**
     * Method that retrieves the index of a specific vertex.
     *
     * @param v The target vertex whose index needs to be found.
     * @return the index of the vertex if found; otherwise, -1.
     */
    public int getIndex(V v);

    /**
     * Method that retrieves all friends (connected vertices)
     * of a vertex using its index.
     *
     * @param index The index of the vertex whose friends are needed.
     * @return a list of integers representing the indexes of
     *         all vertices connected to the specified vertex.
     */
    public List<Integer> getFriends(int index);

    /**
     * Method that retrieves the degree of a vertex.
     *
     * @param v The index of the vertex whose degree needs to be found.
     * @return the degree of the vertex if found; otherwise, -1.
     */
    public int getDegree(int v);

    /**
     * Method that prints all relationships between vertices.
     */
    public void printRelationships();

    /**
     * Method that clears the graph by removing all its vertices
     * and relationships.
     */
    public void clear();

    /**
     * Method that inserts a vertex into the graph.
     *
     * @param vertex The vertex to insert into the graph.
     * @return true if the vertex was successfully inserted;
     *         otherwise, false.
     */
    public boolean addVertex(V vertex);

    /**
     * Method that adds a relationship between two vertices.
     *
     * @param u The index of the first vertex.
     * @param v The index of the second vertex.
     * @return true if the relationship was successfully created;
     *         otherwise, false.
     */
    public boolean addRelationship(int u, int v);

    /**
     * Overloaded addRelationship method.
     * Method that inserts a relationship using a Relationship object.
     *
     * @param e The relationship to add.
     * @return true if the relationship was successfully added;
     *         otherwise, false.
     */
    public boolean addRelationship(Relationship e);

    /**
     * Method that removes a specific vertex from the graph.
     *
     * @param vertex The target vertex to remove, if it exists.
     * @return true if the vertex was successfully removed; otherwise, false.
     */
    public boolean remove(V vertex);

    /**
     * Overloaded remove method.
     * Method that removes a relationship between two vertices.
     *
     * @param u The index of the first vertex.
     * @param v The index of the second vertex.
     * @return true if the relationship was successfully removed; otherwise, false.
     */
    public boolean remove(int u, int v);

    /**
     * Overloaded remove method.
     * Method that removes a relationship using a Relationship object.
     *
     * @param e The relationship to remove.
     * @return true if the relationship was successfully removed; otherwise, false.
     */
    public boolean remove(Relationship e);

    /**
     * Method that performs a Depth-First Search (DFS)
     * starting from the specified vertex.
     *
     * @param v The vertex where the search begins.
     * @return a SearchTree containing the DFS traversal results.
     */
    public FriendsGraph<V>.SearchTree dfs(V v);

    /**
     * Method that performs a Breadth-First Search (BFS)
     * starting from the specified vertex.
     *
     * @param v The vertex where the search begins.
     * @return a SearchTree containing the BFS traversal results.
     */
    public FriendsGraph<V>.SearchTree bfs(V v);

}