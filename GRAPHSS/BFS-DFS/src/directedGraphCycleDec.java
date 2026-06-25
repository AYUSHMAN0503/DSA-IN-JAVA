//https://www.geeksforgeeks.org/problems/detect-cycle-in-a-directed-graph/1

//cycle detection in directed graph using DFS...
//O(V+E) + O(V)
import java.util.ArrayList;

public class directedGraphCycleDec {
    private boolean dfsCheck(int node, ArrayList<ArrayList<Integer>> adj, int[] vis, int[] pathVis){
        vis[node] = 1;
        pathVis[node] = 1;

        //  traverse for adjacent nodes
        for(int it: adj.get(node)){
            if(vis[it] == 0){
                if(dfsCheck(it, adj, vis, pathVis) == true)
                    return true;
            }
            // if the node has been previously visited
            // but it has to be visited on the smae path
            else if (pathVis[it] == 1) {
                return true;
            }
        }
        pathVis[node] =0;
        return false;
    }


    // detect cycle in a directed graph
    public boolean isCyclic(int V, ArrayList<ArrayList<Integer>> adj){
        int[] vis = new int[V];
        int[] pathVis = new int[V];

        for (int i = 0; i < V; i++) {
            if(vis[i] == 0){
                if(dfsCheck(i, adj, vis, pathVis) == true) return true;
            }
        }
        return false;
    }
}
