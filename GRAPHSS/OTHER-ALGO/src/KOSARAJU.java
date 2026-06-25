//https://www.geeksforgeeks.org/problems/strongly-connected-components-kosarajus-algo/1

import java.util.*;

public class KOSARAJU {
    public int kosaraju(ArrayList<ArrayList<Integer>> adj){
        int V = adj.size();
        int[] vis = new int[V];
        Stack<Integer> st = new Stack<>();
        // do dfs and fill stack
        for (int i = 0; i < V; i++) {
            if(vis[i] == 0){
                dfs(i,vis, adj,st);
            }
        }
        ArrayList<ArrayList<Integer>> adjT = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adjT.add(new ArrayList<>());
        }
        Arrays.fill(vis,0); //resets visited array
        for (int i = 0; i < V; i++) {
            for (int it : adj.get(i)) {
                adjT.get(it).add(i); //ye reverse krega
            }
        }
        //process stack to return the count of sccs
        int scc = 0;
        while(!st.isEmpty()){
            int node = st.pop();
            if(vis[node] == 0){
                scc++;
                dfs3(node, vis, adjT);
            }
        }
        return scc;
    }
    //step 1: perfrom dfs and store nodes in stack by finishing time
    private void dfs(int node, int[] vis, ArrayList<ArrayList<Integer>> adj, Stack<Integer> st){
        vis[node] = 1;
        for(int it: adj.get(node)){
            if(vis[it] == 0){
                dfs(it, vis, adj, st);
            }
        }
        st.push(node);
    }
    //step 2: perform dfs on transposed graph
    private void dfs3(int node, int[] vis, ArrayList<ArrayList<Integer>> adjT) {
        vis[node] = 1;
        for (int it : adjT.get(node)) {
            if (vis[it] == 0) {
                dfs3(it, vis, adjT);
            }
        }
    }

}

    /* Build transpose graph:
     For every directed edge i -> it in the original graph,
     we reverse it to it -> i in the transpose graph.
     adj[i] gives all nodes 'it' such that i -> it.
     Therefore, to reverse the edge, we insert i into adjT[it].
     So adjT.get(it).add(i) stores the reversed direction.

     Example:
     If adj[0] = [2], it means 0 -> 2 in original graph.
     Transpose must have 2 -> 0, so we do adjT[2].add(0). */