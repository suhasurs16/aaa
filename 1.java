
import java.util.*;

public class Bell {

    static final int INF = 99999;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of vertices: ");
        int n = sc.nextInt();

        int[][] graph = new int[n][n];
        int[] dist = new int[n];
        int[] parent = new int[n];

        System.out.println("Enter the cost matrix:");
        System.out.println("Enter 99999 for no direct connection.");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                graph[i][j] = sc.nextInt();
            }
        }

        System.out.print("Enter the source vertex: ");
        int src = sc.nextInt();

        Arrays.fill(dist, INF);
        Arrays.fill(parent, -1);

        dist[src] = 0;

        // Bellman-Ford Algorithm
        for (int k = 1; k < n; k++) {

            for (int i = 0; i < n; i++) {

                for (int j = 0; j < n; j++) {

                    if (graph[i][j] != INF &&
                        dist[i] != INF &&
                        dist[i] + graph[i][j] < dist[j]) {

                        dist[j] = dist[i] + graph[i][j];
                        parent[j] = i;
                    }
                }
            }
        }

        // Negative Cycle Check
        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                if (graph[i][j] != INF &&
                    dist[i] != INF &&
                    dist[i] + graph[i][j] < dist[j]) {

                    System.out.println("Negative weight cycle detected.");
                    sc.close();
                    return;
                }
            }
        }

        // Bellman-Ford Output
        System.out.println("\nBellman-Ford Shortest Paths:");

        for (int i = 0; i < n; i++) {

            System.out.print("To Vertex " + i + ": ");

            if (dist[i] == INF) {
                System.out.println("No path");
            } else {
                System.out.print("Cost = " + dist[i] + ", Path = ");
                printPath(parent, i);
                System.out.println();
            }
        }

        // Path Vector Routing Output
        System.out.println("\nPath Vector Routing:");

        for (int i = 0; i < n; i++) {

            System.out.print("To Vertex " + i + ": ");

            if (dist[i] == INF) {
                System.out.println("No path");
            } else {
                System.out.print("Cost = " + dist[i] + ", Path = ");
                printPath(parent, i);
                System.out.println();
            }
        }

        sc.close();
    }

    // Print shortest path
    static void printPath(int[] parent, int v) {

        if (v == -1)
            return;

        printPath(parent, parent[v]);

        if (parent[v] != -1)
            System.out.print(" -> ");

        System.out.print(v);
    }
}
