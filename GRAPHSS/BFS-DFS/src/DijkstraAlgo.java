// min heap- take shortest distance..
// parent arr, dist arr,

// undirected graph h ye!!

import java.util.*;

class Pair {
    int first;   // distance
    int second;  // node

    Pair(int first, int second) {
        this.first = first;
        this.second = second;
    }
}

public class DijkstraAlgo {
    public static List<Integer> shortestPath(int n, int m, int[][] edges) {
        // Build adjacency list with weight: adj[node] = [ [adjNode, weight], ... ]
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < m; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            int wt = edges[i][2];

            adj.get(u).add(new Pair(v, wt));
            adj.get(v).add(new Pair(u, wt)); // Undirected graph
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>((x, y) -> x.first - y.first);
        int[] dist = new int[n + 1];
        int[] parent = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            dist[i] = (int) 1e9;
            parent[i] = i;
        }

        dist[1] = 0;
        pq.add(new Pair(0, 1));

        while (!pq.isEmpty()) {
            Pair it = pq.poll();
            int node = it.second;
            int dis = it.first;

            for (Pair neighbor : adj.get(node)) {
                int adjNode = neighbor.first;
                int edW = neighbor.second;

                if (dis + edW < dist[adjNode]) {
                    dist[adjNode] = dis + edW;
                    pq.add(new Pair(dist[adjNode], adjNode));
                    parent[adjNode] = node;
                }
            }
        }

        List<Integer> path = new ArrayList<>();
        if (dist[n] == (int) 1e9) {
            path.add(-1);
            return path; // no path exists
        }

        // Backtrack path from destination node to source
        int node = n;
        while (parent[node] != node) {
            path.add(node);
            node = parent[node];
        }
        path.add(1); // Add the source node

        Collections.reverse(path);
        return path;
    }

    public static void main(String[] args) {
        int n = 5, m = 6;
        int[][] edges = {
                {1, 2, 2},
                {1, 3, 4},
                {2, 3, 1},
                {2, 4, 7},
                {3, 5, 3},
                {4, 5, 1}
        };

        List<Integer> shortestPath = shortestPath(n, m, edges);
        System.out.println("Shortest path from 1 to " + n + " is: " + shortestPath);
    }
}
