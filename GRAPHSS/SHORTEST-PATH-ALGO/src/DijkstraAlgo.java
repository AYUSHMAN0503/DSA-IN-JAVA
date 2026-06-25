import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;
//this is the code for full construction of path
import java.util.*;

class DijkstraAlgoo {
    static class Pair {
        int node, dist;
        Pair(int node, int dist) {
            this.node = node;
            this.dist = dist;
        }
    }

    static int[] dijkstra(int V, ArrayList<ArrayList<Pair>> adj, int S) {
        PriorityQueue<Pair> pq =
                new PriorityQueue<>((a, b) -> a.dist - b.dist);

        int[] dist = new int[V];
        int[] parent = new int[V];
        Arrays.fill(dist, (int)1e9);

        // initialize parent array
        for(int i = 0; i < V; i++) {
            parent[i] = i;
        }
        dist[S] = 0;
        pq.add(new Pair(S, 0));
        while (!pq.isEmpty()) {
            Pair p = pq.poll();
            int node = p.node;
            int distance = p.dist;

            // skip outdated entries
            if(distance > dist[node]) continue;

            for (Pair it : adj.get(node)) {
                int adjNode = it.node;
                int edgeWeight = it.dist;
                if (distance + edgeWeight < dist[adjNode]) {
                    dist[adjNode] = distance + edgeWeight;
                    parent[adjNode] = node;
                    pq.add(new Pair(adjNode, dist[adjNode]));
                }
            }
        }

        // Example: print shortest path from source S to node V-1
        int target = V - 1;
        if(dist[target] == (int)1e9) {
            System.out.println("No path exists");
        } else {
            ArrayList<Integer> path = new ArrayList<>();
            while(parent[target] != target) {
                path.add(target);
                target = parent[target];
            }

            path.add(target);
            Collections.reverse(path);
            System.out.println("Shortest Path: " + path);
        }
        return dist;
    }
}
//this is the code when we are asked to just print distances from source
public class DijkstraAlgo {
    static class Pair{
        int node, dist;
        Pair(int node, int dist){
            this.node = node;
            this.dist = dist;
        }
    }
    static int[] dijkstra(int V, ArrayList<ArrayList<Pair>> adj, int S){
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> a.dist - b.dist);
        int[] dist = new int[V];
        Arrays.fill(dist, (int)(1e9));

        dist[S] = 0;
        pq.add(new Pair(S,0));

        while(!pq.isEmpty()){
            Pair p = pq.poll();
            int node = p.node;
            int distance = p.dist;

            for(Pair it: adj.get(node)){
                int adjNode = it.node;
                int edgeWeight = it.dist;

                if(distance + edgeWeight<dist[adjNode]){
                    dist[adjNode] = distance + edgeWeight;
                    pq.add(new Pair(adjNode, dist[adjNode]));
                }
            }
        }
        return dist;
    }
}
