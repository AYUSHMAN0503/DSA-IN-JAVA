// cycle detection in an undirected graph using BFS...

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class cycleDetBFS {
    static class Pair{
        int first;
        int second;
        Pair(int first, int second){
            this.first = first;
            this.second = second;
        }
    }
    public boolean isCycle(int V, ArrayList<ArrayList<Integer>> adj){
        boolean[] vis  = new boolean[V];
        for(int i =0;i<V;i++) vis[i] = false;
        for(int i =0; i<V; i++){
            if(!vis[i]){
                if(checkForCyc(i,V,adj,vis));
            }
        }
        return false;
    }
    public boolean checkForCyc(int src, int V, ArrayList<ArrayList<Integer>> adj, boolean[] vis){
        vis[src] = true;
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(src,-1));
        while(!q.isEmpty()){
            int node= q.peek().first;
            int parent = q.peek().second;
            q.remove();

            for(int ad: adj.get(node)){
                if(!vis[ad]){
                    vis[ad] = true;
                    q.add(new Pair(ad, node));
                }
                else if (parent!= ad){ //If we encounter a visited neighbor that is not the parent node, then a cycle exists in the graph.

                    /*Why this works 🧠
                    Because:
                    Visiting parent again → normal in undirected graph
                    Visiting any other visited node → cycle exists
                    return true;*/
                }
            }
        }
        return false;
    }

}
