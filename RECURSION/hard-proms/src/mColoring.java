class mColoring {
    boolean graphColoring(int v, int[][] edges, int m) {
        // Step 1: Build adjacency matrix from edge list
        int[][] graph = new int[v][v];

        for (int[] edge : edges) {
            int u = edge[0];
            int w = edge[1];
            graph[u][w] = 1;
            graph[w][u] = 1;
        }

        // Step 2: Initialize colors array
        int[] colors = new int[v];

        // Step 3: Start recursive coloring from node 0
        return solve(0, graph, colors, m, v);
    }

    private boolean solve(int node, int[][] graph, int[] colors, int m, int v) {
        if (node == v) return true;

        for (int c = 1; c <= m; c++) {
            if (isSafe(node, graph, colors, v, c)) {
                colors[node] = c;
                if (solve(node + 1, graph, colors, m, v)) return true;
                colors[node] = 0; // backtrack
            }
        }

        return false;
    }

    private boolean isSafe(int node, int[][] graph, int[] colors, int v, int color) {
        for (int i = 0; i < v; i++) {
            if (graph[node][i] == 1 && colors[i] == color) {
                return false;
            }
        }
        return true;
    }
}
