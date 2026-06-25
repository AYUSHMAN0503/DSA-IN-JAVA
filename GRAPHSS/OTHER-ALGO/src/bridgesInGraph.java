//https://leetcode.com/problems/critical-connections-in-a-network/
// tarjan's algo of time in and lowest time
import java.util.*;

public class bridgesInGraph {
    private int timer = 1;
    private void dfs(int node, int parent, boolean[] vis, List<List<Integer>>adj, int[] tin, int[] low, List<List<Integer>> bridges){
        vis[node] = true;
        tin[node] = low[node] = timer++; // Set discovery and low-link time

        //explore neighbours
        for(int neighbour: adj.get(node)){
            if(neighbour == parent) continue;
            if(!vis[neighbour]){
                //recurse on unvisited neighbour
                dfs(neighbour, node, vis, adj, tin, low, bridges);
                //update low link value
                low[node] = Math.min(low[node], low[neighbour]);

                //check if it is a bridge
                if(low[neighbour]>tin[node]){
                    bridges.add(Arrays.asList(neighbour, node));
                }
            } else {
                // Back edge: update low-link
                low[node] = Math.min(low[node], low[neighbour]);
            }
        }
    }
    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        for (List<Integer> e : connections) {
            int u = e.get(0);
            int v = e.get(1);
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] vis = new boolean[n];
        int[] tin = new int[n];
        int[] low = new int[n];
        List<List<Integer>> bridges = new ArrayList<>();

        // DFS for all components
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                dfs(i, -1, vis, adj, tin, low, bridges);
            }
        }

        return bridges;
    }
}
