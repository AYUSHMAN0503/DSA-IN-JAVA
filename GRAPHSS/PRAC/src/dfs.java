import java.util.ArrayList;

public class dfs {
    public ArrayList<Integer> dfs(int V, ArrayList<ArrayList<Integer>> adj){
        ArrayList<Integer> res = new ArrayList<>();
        boolean[] vis = new boolean[V+1];
        vis[0]  = true;
        dfsss(0,vis,adj,res);
        return res;
    }
    public static void dfsss(int node, boolean[] vis, ArrayList<ArrayList<Integer>> adj, ArrayList<Integer> ls){
        vis[node] = true;
        ls.add(node);
        for(Integer it: adj.get(node)){
            if(!vis[it]){
                dfsss(it, vis, adj,ls);
            }
        }
    }
}
