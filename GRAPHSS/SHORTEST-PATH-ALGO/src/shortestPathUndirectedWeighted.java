//https://www.geeksforgeeks.org/problems/shortest-path-in-weighted-undirected-graph/1
import java.util.*;

public class shortestPathUndirectedWeighted {
    static class Pair{
        int dist;
        int node;
        Pair(int _dist, int _node){
            dist = _dist;
            node = _node;
        }
    }

    public static List<Integer> shortestPath(int n, int m, int edges[][]) {

        // Step 1: Build adjacency list
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for(int i = 0; i <= n; i++){
            adj.add(new ArrayList<>());
        }

        for(int i = 0; i < m; i++){
            int u = edges[i][0];
            int v = edges[i][1];
            int w = edges[i][2];

            adj.get(u).add(new Pair( w,v));//weight, node
            adj.get(v).add(new Pair(w,u));
        }
        PriorityQueue<Pair> pq = new PriorityQueue<>((x,y) -> x.dist-y.dist);
        int[] dist = new int[n+1];
        int[] parent = new int[n+1];
        for (int i = 1; i <=n; i++) {
            dist[i] = (int)(1e9);
            parent[i] = i;
        }

        dist[1] = 0;
        pq.add(new Pair(0, 1));
        while(!pq.isEmpty()){
            Pair it = pq.poll();
            int node = it.node;
            int dis = it.dist;

            for(Pair iter : adj.get(node)){
                int adjNode = iter.node;
                int edW = iter.dist;
                if(dis+edW<dist[adjNode]){
                    dist[adjNode] = edW+dis;
                    pq.add(new Pair(dis+edW, adjNode));
                    parent[adjNode] = node;
                }
            }
        }

        //s4: construct path from 1 to n
        List<Integer> path = new ArrayList<>();
        if(dist[n] == (int)1e9){
            path.add(-1);
            return path;
        }
        int node = n;
        while (parent[node] != node){
            path.add(node);
            node = parent[node];
        }
        path.add(1);
        Collections.reverse(path);
        return path;
    }
}
