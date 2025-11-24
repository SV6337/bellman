import java.util.Scanner;

public class BellmanFord {
    private int[] distances;
    private int numberOfVertices;
    public static final int MAX_VALUE = 999;

    public BellmanFord(int numberOfVertices) {
        this.numberOfVertices = numberOfVertices;
        distances = new int[numberOfVertices + 1];
    }

    public void evaluate(int source, int[][] adjacencyMatrix) {
        // Step 1: Initialize distances
        for (int i = 1; i <= numberOfVertices; i++) {
            distances[i] = MAX_VALUE;
        }
        distances[source] = 0;

        // Step 2: Relax edges (V-1 times)
        for (int i = 1; i <= numberOfVertices - 1; i++) {
            for (int u = 1; u <= numberOfVertices; u++) {
                for (int v = 1; v <= numberOfVertices; v++) {
                    if (adjacencyMatrix[u][v] != MAX_VALUE) {
                        if (distances[v] > distances[u] + adjacencyMatrix[u][v]) {
                            distances[v] = distances[u] + adjacencyMatrix[u][v];
                        }
                    }
                }
            }
        }

        // Step 3: Print shortest distances
        for (int i = 1; i <= numberOfVertices; i++) {
            System.out.println("Distance from source " + source + " to " + i + " is " + distances[i]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the number of vertices:");
        int n = scanner.nextInt();

        int[][] adjacencyMatrix = new int[n + 1][n + 1];

        System.out.println("Enter the adjacency matrix:");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                adjacencyMatrix[i][j] = scanner.nextInt();

                if (i == j) {
                    adjacencyMatrix[i][j] = 0; // distance to itself is 0
                }
                if (adjacencyMatrix[i][j] == 0 && i != j) {
                    adjacencyMatrix[i][j] = MAX_VALUE; // no edge → infinity
                }
            }
        }

        System.out.println("Enter the source vertex:");
        int source = scanner.nextInt();

        BellmanFord bf = new BellmanFord(n);
        bf.evaluate(source, adjacencyMatrix);

        scanner.close();
    }
}
