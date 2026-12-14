package GraphProject.src.Graph;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


/**
 * Main class to test the program.
 * Reads files, prepares data, and tests the graph.
 */
public class TestGraph {

    private static final String relationshipFilename = "Projects/Project 4/GraphProject/src/data/relationships.txt";
    private static final String studentsFilename = "Projects/Project 4/GraphProject/src/data/students.csv";

    public static void main(String[] args) throws FileNotFoundException {
        ArrayList<String> students = new ArrayList<>();

        // Extract data from the students file
        try {
            students = readData();
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        }

        System.out.println("\nThe names read from file are: ");
        printStudents(students);

        shuffler(students);
        System.out.println("\nThe shuffled names are ");
        printStudents(students);

        int[][] relationships = readRelationships();

        FriendsGraph<String> graph = new FriendsGraph<>(students);

        for (int i = 0; i < relationships.length; i++) {
            graph.addRelationship(new Relationship(relationships[i][0], relationships[i][1]));
        }
        System.out.println("\nThe graph was created with " + graph.getSize() + " students and " + relationships.length + " relationships.");

        System.out.println("The relationship for each student is: ");

        printGraphDFS(graph);

        // Get the student name from user keyboard
        System.out.println("Enter a student name to remove from the graph: ");
        String name = getStudentName();
        if (graph.remove(name))
            System.out.println(name + " was removed from the graph.");
        else
            System.out.println(name + " is not in the graph.");

        printGraphDFS(graph);

    }


    /**
     * Method that read data from the students file and return a String ArrayList of students name.
     *
     * @return A String ArrayList of students name.
     * @throws FileNotFoundException Exception if the file has not been found.
     */
    public static ArrayList<String> readData() throws FileNotFoundException {
        // Arraylist object to store students retrieve from the file
        ArrayList<String> students = new ArrayList<>();

        // read the file that contains students data
        try(Scanner scanner = new Scanner(new File(studentsFilename))) {
            while (scanner.hasNextLine()) {
                String name = scanner.nextLine();   // Read the next line in the file
                students.add(name); // Add each string retrieved to the students list
            }
        }
        // Return the list of students.
        return students;
    }


    /**
     * Method that read the Relationship file data, and return a 2D array of edges.
     *
     * @return 2D array of edges.
     * @throws FileNotFoundException Exception if the file has not been found.
     */
    public static int[][] readRelationships() throws FileNotFoundException {
        List<int[]> rows = new ArrayList<>();

        try(Scanner scanner = new Scanner(new File(relationshipFilename))) {
            while(scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] numStrings = line.trim().split("\\s+");

                // Create an array of integers for this row
                int[] row = new int[numStrings.length];

                for (int i = 0; i < numStrings.length; i++) {
                    row[i] = Integer.parseInt(numStrings[i]);
                }

                // Add the row to the rows list
                rows.add(row);
            }
        }

        // Convert List of int[] to int[][]
        int[][] edges = new int[rows.size()][];

        //
        for (int i = 0; i < rows.size(); i++) {
            edges[i] = rows.get(i);
        }

        return edges;
    }


    /**
     * Method to shuffle the student names.
     *
     * @param students
     */
    public static void shuffler(ArrayList<String> students) {
        for (int i = 0; i < students.size(); i++) {
            int randomIndex = (int) (Math.random() * students.size());
            String temp = students.get(i);
            students.set(i, students.get(randomIndex));
            students.set(randomIndex, temp);
        }
    }

    /**
     * Method to get the student name from the user via scanner.
     *
     * @return A string value represent the student name getting from scanner.
     */
    public static String getStudentName() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter your name: ");
            String name = scanner.nextLine();
            return name;
        }
    }


    /**
     * Method to print all student names.
     *
     * @param students ArrayList of contains students name, type String.
     */
    public static void printStudents(ArrayList<String> students) {
        System.out.print("[");
        for (int index = 0; index < students.size(); index++) {
            System.out.print(students.get(index));
            if (index < students.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }


    /**
     *  Method to print the graph using DFS.
     *
     * @param graph
     */
    public static void printGraphDFS(FriendsGraph<String> graph) {
        // Create an object from the FriendGraph named SearchTree that is a subclass.
        FriendsGraph<String>.SearchTree dfs;

        for (int i = 0; i < graph.vertices.size(); i++) {
            dfs = graph.dfs(graph.vertices.get(i));
            if (dfs.getNumberOfVerticesFound() == 1) {
                System.out.println("\n" + graph.vertices.get(i) + " is a friendless student");
                continue;
            }
            System.out.println("\n" + graph.vertices.get(i) + " with index " + i + "  is in a group of  " + dfs.getNumberOfVerticesFound() + " Friends");
            java.util.List<Integer> searchOrders = dfs.getSearchOrder();
            for (int j = 0; j < searchOrders.size(); j++) {
                System.out.print(graph.getVertex(searchOrders.get(j)));
                if (j < searchOrders.size() - 1) {
                    System.out.print(" -> ");
                }
            }
        }

        System.out.println();
    }

}
