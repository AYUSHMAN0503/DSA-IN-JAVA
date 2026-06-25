//https://www.geeksforgeeks.org/problems/shortest-path-in-undirected-graph/1
import java.util.*;
public class shortestPathInDAG {
    static class Pair{
        int first, second;
        Pair(int first, int second){
            this.first = first;
            this.second = second;
        }
    }
    private void topoSort(int node, ArrayList<ArrayList<Pair>> adj, int[] vis, Stack<Integer> st){
        vis[node] = 1;
        for(Pair it: adj.get(node)){
            int v = it.first; // extracts neighbour node, first = neighbour, second = weight;
            if(vis[v] == 0){
                topoSort(v, adj, vis, st);
            }
        }
        st.push(node);
    }
    public int[] shortestPath(int V, int E, int[][] edges){
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            ArrayList<Pair> temp = new ArrayList<Pair>();
            adj.add(temp);
        }
        for (int i = 0; i < E; i++) {
            int u = edges[i][0];
            int v= edges[i][1];
            int wt = edges[i][2];
            adj.get(u).add(new Pair(v, wt));
        }
        int[] vis = new int[V];
        //Now, we perform topo sort using DFS technique
        //and store the result in the stack st.

        Stack < Integer > st = new Stack < > ();
        for (int i = 0; i < V; i++) {
            if (vis[i] == 0) {
                topoSort(i, adj, vis, st);
            }
        }
        //make a dist array
        int[] dist = new int[V];
        for (int i = 0; i < V; i++) {
            dist[i] = (int)(1e9);
        }
        dist[0] = 0;
        while(!st.isEmpty()){
            int node = st.peek();
            st.pop();

            for (int i = 0; i < adj.get(node).size(); i++) {
                int v= adj.get(node).get(i).first;
                int wt = adj.get(node).get(i).second;

                if(dist[node] + wt < dist[v]){
                    dist[v] = wt + dist[node];
                }
            }
        }
        for (int i = 0; i < V; i++) {
            if(dist[i] == 1e9) dist[i] = -1;
        }
        return dist;
    }
}
