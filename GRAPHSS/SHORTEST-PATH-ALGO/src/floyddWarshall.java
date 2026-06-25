import java.util.*;

public class floyddWarshall {
    static final int INF = (int)1e9; // large value to represent no path
    public static void floydWarshall(int[][] dist, int n) {
        // k = intermediate node
        for (int k = 0; k < n; k++) {
            // i = source node
            for (int i = 0; i < n; i++) {
                // j = destination node
                for (int j = 0; j < n; j++) {
                    if (dist[i][k] == INF || dist[k][j] == INF)
                        continue;
                    dist[i][j] = Math.min(dist[i][j],
                            dist[i][k] + dist[k][j]);

                }
            }
        }
    }

    public static void main(String[] args) {

        int n = 4;

        int[][] graph = {
                {0,   5,  INF, 10},
                {INF, 0,  3,   INF},
                {INF, INF, 0,  1},
                {INF, INF, INF, 0}
        };

        floydWarshall(graph, n);

        System.out.println("Shortest distance matrix:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (graph[i][j] == INF)
                    System.out.print("INF ");
                else
                    System.out.print(graph[i][j] + " ");
            }
            System.out.println();
        }
    }
}