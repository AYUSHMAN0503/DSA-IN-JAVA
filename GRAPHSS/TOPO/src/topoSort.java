//topological sort or topo sort is a linear ordering of vertices in a directed acyclic graph such that for directed graph edge u+v vertex, u comes before v in the ordering
// u --> v

// when to use: Scheduling tasks with dependencies like course prerequisites).
//Compilation order of files.
//Resolving symbols in linkers.


// Properties:
/*Only applicable on Directed Acyclic Graphs (DAGs).
        There can be more than one valid topo sort.

 Two common algorithms:
        DFS-based (Post-order + Stack)
        Kahn's Algorithm (BFS using indegree) */


import java.util.*;

public class topoSort {
    private static void dfs(int node, int vis[], Stack<Integer> st, ArrayList<ArrayList<Integer>> adj){
        vis[node] = 1;
        for(int it: adj.get(node)){
            if(vis[it] == 0){
                dfs(it,vis, st, adj);
            }
        }
        st.push(node);
    }


    // function to return list containing verticess in topo sort
    static int[] Toposort(int V, ArrayList<ArrayList<Integer>> adj){
        int vis[] = new int[V];
        Stack<Integer> st = new Stack<Integer>();
        for (int i = 0; i < V; i++) {
            if(vis[i] == 0){
                dfs(i, vis, st, adj);
            }
        }

        int[] ans = new int[V];
        int i =0;
        while(!st.isEmpty()){
            ans[i++] = st.peek();
            st.pop();
        }

        return ans;
    }
    public static void main(String[] args) {
        int V = 6;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
        adj.get(2).add(3);
        adj.get(3).add(1);
        adj.get(4).add(0);
        adj.get(4).add(1);
        adj.get(5).add(0);
        adj.get(5).add(2);

        int[] ans = topoSort.Toposort(V, adj);
        for (int node : ans) {
            System.out.print(node + " ");
        }
        System.out.println(" ");
    }

}
