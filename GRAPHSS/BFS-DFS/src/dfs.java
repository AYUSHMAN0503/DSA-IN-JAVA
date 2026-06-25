// time complexity: O(N)+(2*E)

import java.util.*;

public class dfs {
    public static void depthFirstSearch(int node, boolean vis[], ArrayList<ArrayList<Integer>> adj, ArrayList<Integer>ls) {

        // making current node as visited
        vis[node] = true;
        ls.add(node);

        // getting neighbour nodes
        for (Integer it : adj.get(node)) {
            if(!vis[it]){
                depthFirstSearch(it, vis, adj, ls);
            }
        }
    }

    // function to return a list of containing the dfs traversal of the graph.
    public ArrayList<Integer> dfsOfGraph(int V, ArrayList<ArrayList<Integer>> adj){
        boolean vis[] = new boolean[V+1]; // vis = visited, also V = vertices
        vis[0] = true;
        ArrayList<Integer> ls = new ArrayList<>(); // ls = list
        depthFirstSearch(0, vis, adj, ls);
        return ls;
    }
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            adj.add(new ArrayList<>());
        }
        adj.get(0).add(2);
        adj.get(2).add(0);
        adj.get(0).add(1);
        adj.get(1).add(0);
        adj.get(0).add(3);
        adj.get(3).add(0);
        adj.get(2).add(4);
        adj.get(4).add(2);

        dfs d1 = new dfs();
        ArrayList<Integer> ans = d1.dfsOfGraph(5, adj);
        int n = ans.size();
        for (int i = 0; i < n; i++) {
            System.out.print(ans.get(i) + " ");
        }
    }
}
