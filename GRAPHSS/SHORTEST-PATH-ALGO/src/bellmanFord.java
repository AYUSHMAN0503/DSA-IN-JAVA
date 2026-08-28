//https://www.geeksforgeeks.org/problems/distance-from-the-source-bellman-ford-algorithm/1

import java.util.ArrayList;
import java.util.Arrays;
/*   edges: vector of vectors which represents the graph
*   S: source vertex to start traversing graph with
*   V: number of vertices          */

public class bellmanFord {
    static int[] bellman_ford_2d(int V, int[][] edges, int S){
        int INF = (int) 1e8;
        int[] dist = new int[V];
        //step1: initialize distances
        for (int i = 0; i < V; i++) {
            dist[i] = INF;
        }
        dist[S] = 0;
        // s2: relax all edges
        for (int i =0; i<V-1; i++){
            for(int[] e :edges){
                int u = e[0];
                int v = e[1];
                int wt = e[2];

                if(dist[u] != INF && dist[u] + wt < dist[v]){
                    dist[v] = dist[u] + wt;
                }
            }
        }
        // s3: check for negative cycle
        for(int [] e: edges){
            int u = e[0];
            int v = e[1];
            int wt = e[2];
            if(dist[u] != INF && dist[u]+wt<dist[v]){
                return new int[]{-1};
            }
        }
        return dist;
    }

    static int[] bellman_ford(int V, ArrayList<ArrayList<Integer>> edges, int S) {
        int[] dist = new int[V];
        for (int i = 0; i < V; i++) dist[i] = (int)(1e8);
        dist[S] = 0;
        // V x E
        for (int i = 0; i < V - 1; i++) {
            for (ArrayList<Integer> it : edges) {
                int u = it.get(0);
                int v = it.get(1);
                int wt = it.get(2);
                if (dist[u] != 1e8 && dist[u] + wt < dist[v]) {
                    dist[v] = dist[u] + wt;
                }
            }
        }
        // Nth relaxation to check negative cycle
        for (ArrayList<Integer> it : edges) {
            int u = it.get(0);
            int v = it.get(1);
            int wt = it.get(2);
            if (dist[u] != 1e8 && dist[u] + wt < dist[v]) {
                int[] temp = new int[1];
                temp[0] = -1;
                return temp;
            }
        }
        return dist;
    }
    public ArrayList<Integer> bellmanGFGSolution(int V, int[][] edges, int src){
        int INF = (int) 1e8;
        ArrayList<Integer> dist = new ArrayList<>();
        for(int i =0; i<V; i++){
            dist.add(INF);
        }
        dist.set(src, 0);
        for(int i =0; i<V-1; i++){
            for(int[] e: edges){
                int u = e[0];
                int v = e[1];
                int wt = e[2];

                if(dist.get(u) != INF && dist.get(u) + wt< dist.get(v)){
                    dist.set(v, dist.get(u)+wt);
                }
            }
        }
        for(int[] e : edges){
            int u = e[0];
            int v = e[1];
            int wt = e[2];
            if(dist.get(u) != INF &&
                    dist.get(u) + wt < dist.get(v)){
                return new ArrayList<>(Arrays.asList(-1));
            }
        }
        return dist;
    }
}
