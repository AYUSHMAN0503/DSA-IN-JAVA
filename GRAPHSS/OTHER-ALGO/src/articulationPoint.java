//https://www.geeksforgeeks.org/problems/articulation-point-1/1
import java.util.*;

public class articulationPoint {
    private int timer = 1;
    public ArrayList<Integer> articulationPoints(int V, ArrayList<ArrayList<Integer>> adj) {
        int[] vis = new int[V], tin = new int[V], low = new int[V], mark = new int[V];
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i =0; i<V; i++){
            if(vis[i] == 0){
                dfs(i, -1, vis, tin, low, mark, adj);
            }
        }
        for (int i = 0; i < V; i++) {
            if(mark[i] == 1) ans.add(i);
        }
        if(ans.isEmpty()) ans.add(-1);
        return ans;
    }

    private void dfs(int node, int parent, int[] vis, int [] tin, int[] low, int[] mark, ArrayList<ArrayList<Integer>> adj){
        vis[node] = 1;
        tin[node] = low[node] = timer++;
        int child = 0;

        for(int neighbour: adj.get(node)){
            if(neighbour == parent) continue;

            if(vis[neighbour] == 0){
                dfs(neighbour, node, vis, tin, low ,mark, adj);
                low[node] = Math.min(low[node], low[neighbour]);

                //articulation condition
                if(low[neighbour] >= tin[node] && parent !=-1){
                    mark[node] = 1;
                }
                child++; //increment child by one
            } else {
                low[node] = Math.min(low[node], tin[neighbour]);
            }
        }
        if(parent == -1 && child>1){
            mark[node] = 1;
        }
    }
}
