package GraphProject.src.Graph;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * FriendGraph class that represent a graph.
 * Stores vertices and their relationships; implements graph operations and traversal.
 *
 * @param <V> The type of the graph.
 */
public class FriendsGraph<V> implements Graph<V> {

    /*** ArrayList containing all vertices from the graph **/
    protected List<V> vertices = new ArrayList<>();

    /*** ArrayList containing all friend (relationship) from the graph **/
    protected List<List<Relationship>> friends = new ArrayList<>();


    /*** No args constructor **/
    public FriendsGraph () {
        // empty body
    }

    /**
     * Overloaded constructor with arg, that create vertices only using array of objects.
     *
     * @param vertices An array of objects.
     */
    public FriendsGraph (V[] vertices) {
        for (int i = 0; i < vertices.length; i++) {
            addVertex(vertices[i]); // Add the vertices
        }
    }

    /**
     * Overload constructor with args, that create vertices only using list of objects.
     *
     * @param vertices A list of vertices to add in the graph.
     */
    public FriendsGraph (List<V> vertices) {
        for (int i = 0; i < vertices.size(); i++) {
            addVertex(vertices.get(i));  // Add the vertices
        }
    }

    /**
     * Overloaded constructor with args, that create vertices and edges using array of objects and 2D array.
     *
     * @param vertices The vertices to add to the graph.
     * @param edges A two dimension dynamic array of edges to make relation between
     *              vertices.
     */
    public FriendsGraph (V[] vertices, int[][] edges) {
        for (int i = 0; i < vertices.length; i++) {
            addVertex(vertices[i]);
        }
        createAdjacencyLists(edges, vertices.length);
    }

    /**
     * Overloaded constructor with args. <br>
     * Create vertices and edges using list of objects and 2D array.
     *
     * @param vertices The vertices list.
     * @param edges 2D array that contains all edges.
     */
    public FriendsGraph(List<V> vertices, int[][] edges) {
        for (int i = 0; i < vertices.size(); i++) {
            addVertex(vertices.get(i));
        }
        createAdjacencyLists(edges, vertices.size());
    }


    /**
     * Helper method to create adjacent.
     *
     * @param relationships A two dimension dynamic array of edges to make relation between
     *                      vertices.
     * @param numberOfVertices the number of vertices.
     */
    private void createAdjacencyLists(int[][] relationships, int numberOfVertices) {
        for (int i = 0; i < relationships.length; i++) {
            addRelationship(relationships[i][0], relationships[i][1]);
        }
    }


    /**
     * Method that retrieves the size of the graph.
     *
     * @return an integer representing the number of vertices.
     */
    @Override
    public int getSize() {
        return vertices.size();
    }

    /**
     * Method that retrieves all vertices from the graph.
     *
     * @return a list containing all vertices.
     */
    @Override
    public List<V> getVertices() {
        return vertices;
    }

    /**
     * Method that retrieves a vertex using its index.
     *
     * @param index The index of the vertex to retrieve.
     * @return the vertex at the specified index.
     */
    @Override
    public V getVertex(int index) {
        return vertices.get(index);
    }

    /**
     * Method that retrieves the index of a specific vertex.
     *
     * @param v The target vertex whose index needs to be found.
     * @return the index of the vertex if found; otherwise, -1.
     */
    @Override
    public int getIndex(V v) {
        return vertices.indexOf(v);
    }

    /**
     * Method that retrieves all friends (connected vertices)
     * of a vertex using its index.
     *
     * @param index The index of the vertex whose friends are needed.
     * @return a list of integers representing the indexes of
     * all vertices connected to the specified vertex.
     */
    @Override
    public List<Integer> getFriends(int index) {
        // Create a List of integer value to store all friend found
        List<Integer> result = new ArrayList<>();
        // Walk through the list to get vertex friend
        for (Relationship e : friends.get(index)) {
            result.add(e.target);    // Add each found to the result arraylist
        }
        return result;
    }

    /**
     * Method that retrieves the degree of a vertex.
     *
     * @param v The index of the vertex whose degree needs to be found.
     * @return the degree of the vertex if found; otherwise, -1.
     */
    @Override
    public int getDegree(int v) {
        return friends.get(v).size();
    }

    /**
     * Method that prints all relationships between vertices.
     */
    @Override
    public void printRelationships() {
        for (int u = 0; u < friends.size(); u++) {
            System.out.print(getVertex(u) + " (" + u + "): ");
            for (Relationship e : friends.get(u)) {
                System.out.print("(" + getVertex(e.source) + ", " + getVertex(e.target) + ") ");
            }
            System.out.println();
        }
    }

    /**
     * Method that clears the graph by removing all its vertices
     * and relationships.
     */
    @Override
    public void clear() {
        vertices.clear();       // clear the vertices ArrayList
        friends.clear();        // Clear the relationship Arraylist
    }

    /**
     * Method that inserts a vertex into the graph.
     *
     * @param vertex The vertex to insert into the graph.
     * @return true if the vertex was successfully inserted;
     * otherwise, false.
     */
    @Override
    public boolean addVertex(V vertex) {
        if (!vertices.contains(vertex)) {
            vertices.add(vertex);
            friends.add(new ArrayList<Relationship>());
            return true;
        }
        return false;
    }

    /**
     * Overloaded addRelationship method. <br>
     * Method that inserts a relationship using a Relationship object.
     *
     * @param e The relationship to add.
     * @return true if the relationship was successfully added;
     * otherwise, false.
     */
    @Override
    public boolean addRelationship(Relationship e) {
        // Check for a negative value or out of range value
        if (e.source < 0 || e.source > getSize() - 1) {
            throw new IllegalArgumentException("No such index: " + e.source);
        }
        if (e.target < 0 || e.target > getSize() - 1) {
            throw new IllegalArgumentException("No such index: " + e.target);
        }
        if (!friends.get(e.source).contains(e)) {
            friends.get(e.source).add(e);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Method that adds a relationship between two vertices.
     *
     * @param u The index of the first vertex.
     * @param v The index of the second vertex.
     * @return true if the relationship was successfully created;
     * otherwise, false.
     */
    @Override
    public boolean addRelationship(int u, int v) {
        // Create a relationship object
        Relationship relationship = new Relationship(u, v);
        // return the addRelationship method that will add the relationship object created.
        return addRelationship(relationship);
    }

    /**
     * Method that removes a specific vertex from the graph.
     *
     * @param vertex The target vertex to remove, if it exists.
     * @return true if the vertex was successfully removed; otherwise, false.
     */
    @Override
    public boolean remove(V vertex) {
        Objects.requireNonNull(vertex, "The object must not be null....");
        // Get the element index
        int index = getIndex(vertex);

        // check if the index exist
        if (index == -1) {
            return false;
        }

        // Remove the vertex and all relationships of that vertex
        vertices.remove(index);
        friends.remove(index);

        for (List<Relationship> relationships : friends) {
            relationships.removeIf(e -> e.target == index);
            for (Relationship e : relationships) {
                if (e.source > index) {
                    e.source--;
                }
                if (e.target > index) {
                    e.target--;
                }
            }
        }

        return true;
    }

    /**
     * Overloaded remove method.
     * Method that removes a relationship between two vertices.
     *
     * @param source The index of the first vertex.
     * @param target The index of the second vertex.
     * @return true if the relationship was successfully removed; otherwise, false.
     */
    @Override
    public boolean remove(int source, int target) {
        if (source < 0 || source >= getSize()) throw new IllegalArgumentException("No such index: " + source + "for the source.");
        if (target < 0 || target >= getSize()) throw new IllegalArgumentException("No such index: " + target + "for the target.");

        List<Relationship> relationships = friends.get(source);

        for (int i = 0; i < relationships.size(); i++) {
            if (relationships.get(i).target == target) {
                relationships.remove(i);
                return true;
            }
        }

        return false;
    }

    /**
     * Overloaded remove method.
     * Method that removes a relationship using a Relationship object.
     *
     * @param element The relationship to remove.
     * @return true if the relationship was successfully removed; otherwise, false.
     */
    @Override
    public boolean remove(Relationship element) {
        // Check the object
        Objects.requireNonNull(element, "Relationship must not be null");

        // Call the method remove by index
        return remove(element.source, element.target);
    }

    /**
     * Method that performs a Depth-First Search (DFS)
     * starting from the specified vertex.
     *
     * @param v The vertex where the search begins.
     * @return a SearchTree containing the DFS traversal results.
     */
    @Override
    public FriendsGraph<V>.SearchTree dfs(V v) {
        List<Integer> searchOrder = new ArrayList<>();
        int[] parent = new int[vertices.size()];
        for (int i = 0; i < parent.length; i++) {
            parent[i] = -1;
        }
        boolean[] isVisited = new boolean[vertices.size()];
        dfs(getIndex(v), parent, searchOrder, isVisited);
        return new SearchTree(getIndex(v), parent, searchOrder);
    }

    // Depth First Search

    /**
     * Method that performs a Depth-First Search by exploring a path as deeply
     * as possible before going back to explore another path.
     *
     * @param v The index of the current vertex.
     * @param parent An array that stores the parent of each visited vertex.
     * @param searchOrder A list that stores the order in which vertices are visited.
     * @param isVisited A boolean array that tracks which vertices have been visited.
     */
    private void dfs(int v, int[] parent, List<Integer> searchOrder, boolean[] isVisited) {
        searchOrder.add(v);
        isVisited[v] = true;
        for (Relationship e : friends.get(v)) {
            if (!isVisited[e.target]) {
                parent[e.target] = v;
                dfs(e.target, parent, searchOrder, isVisited);
            }
        }
    }



    /**
     * Method that performs a Breadth-First Search (BFS)
     * starting from the specified vertex.
     *
     * @param v The vertex where the search begins.
     * @return a SearchTree containing the BFS traversal results.
     */
    @Override
    public FriendsGraph<V>.SearchTree bfs(V v) {
        List<Integer> searchOrder = new ArrayList<>();
        int[] parent = new int[vertices.size()];
        for (int i = 0; i < parent.length; i++) {
            parent[i] = -1;
        }
        java.util.LinkedList<Integer> queue = new java.util.LinkedList<>();
        boolean[] isVisited = new boolean[vertices.size()];
        queue.offer(getIndex(v));
        isVisited[getIndex(v)] = true;
        while (!queue.isEmpty()) {
            int u = queue.poll();
            searchOrder.add(u);
            for (Relationship e : friends.get(u)) {
                if (!isVisited[e.target]) {
                    queue.offer(e.target);
                    parent[e.target] = u;
                    isVisited[e.target] = true;
                }
            }
        }
        return new SearchTree(getIndex(v), parent, searchOrder);
    }


    /**
     * Inner class search Tree.
     */
    class SearchTree {
        public int root;
        public int[] parent;
        private List<Integer> searchOrder;

        /**
         * Args constructor.
         *
         * @param root Where to start the graph search.
         * @param parent
         * @param searchOrder The list to make the search on.
         */
        public SearchTree (int root, int[] parent, List<Integer> searchOrder) {
            this.root = root;
            this.parent = parent;
            this.searchOrder = searchOrder;
        }

        /**
         * Method that print the path.
         *
         * @param index the index to start printing.
         */
        public void printPath (int index) {
            // Get the path list
            List<V> path = getPath(index);
            System.out.println("A path from " + vertices.get(root) + " to " + vertices.get(index) + ": ");

            // Read each path to print out
            for (int i = path.size() - 1; i >= 0; i--) {
                System.out.println(path.get(i) + " ");
            }
        }

        /**
         * Method that print the tree.
         */
        public void printTree() {
            System.out.println("Root is : " + vertices.get(root));
            System.out.println("Edges: ");

            // Read the three
            for (int i = 0; i < parent.length; i++) {
                if (parent[i] != -1) {
                    System.out.print("(" + vertices.get(parent[i]) + ", " + vertices.get(i) + ") ");
                }
            }
            System.out.println(); // Jump next line
        }

        /**
         *
         *
         * @param index
         * @return
         */
        public List<V> getPath (int index) {
            // Get an ArrayList to save the path.
            ArrayList<V> path = new ArrayList<>();

            // Read the path until getting out
            do {
                // Add each vertice found in the path ArrayList
                path.add(vertices.get(index));
                // Re-assign index to point the current element
                index = parent[index];
            } while (index != - 1);

            // Return the path
            return path;
        }

        /**
         * Method that retrieve the root value.
         *
         * @return integer value represent the root.
         */
        public int getRoot () {
            return root;
        }

        /**
         * Method that get the parent of a vertices.
         *
         * @param vertice the vertices to retrieve the parent.
         * @return An integer value represented the vertice parent.
         */
        public int getParent(int vertice) {
            return parent[vertice];
        }

        /**
         * Method that retrieve the search order elements.
         *
         * @return elements of the searchOrder list.
         */
        public List<Integer> getSearchOrder() {
            return searchOrder;
        }

        /**
         * Method that retrieve the size of searchOrder list as number of vertices found.
         *
         * @return Size of searchOrder list.
         */
        public int getNumberOfVerticesFound () {
            return searchOrder.size();
        }
    }

}
