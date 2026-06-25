//cycle detection in graph using dfs
import java.util.ArrayList;
public class cycleDecDFS {
        // 0 = unvisited, 1 = visited
    // explore all the connected nodes using this loop
    public boolean isCyc(int V, ArrayList<ArrayList<Integer>> adj){
        int[] vis = new int[V];
        for(int i =0; i<V; i++){
            if(vis[i] == 0){
                if(dfs(i, -1, vis, adj) == true) return true;
            }
        }
        return false;
    }
    private boolean dfs(int node, int parent, int[] vis, ArrayList<ArrayList<Integer>>adj){
        vis[node] = 1;
        for(int adjacentNode : adj.get(node)){
            if(vis[adjacentNode] == 0){
                if(dfs(adjacentNode, node, vis, adj) == true)return true;
            }
            else if(parent != adjacentNode) return false;
        }
        return false;
    }

}
