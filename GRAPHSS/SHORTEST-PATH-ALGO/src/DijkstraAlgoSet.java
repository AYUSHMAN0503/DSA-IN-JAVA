import java.util.*;

public class DijkstraAlgoSet{

    static class Pair {
        int node;
        int dist;
        Pair(int _node, int _dist){
            node = _node;
            dist = _dist;
        }
    }

    static int[] dijkstra(int V, ArrayList<ArrayList<Pair>> adj, int S) {

        // TreeSet sorted by distance
        TreeSet<Pair> set = new TreeSet<>((a, b) -> {
            if(a.dist == b.dist) return a.node - b.node;
            return a.dist - b.dist;
        });

        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[S] = 0;

        set.add(new Pair(S, 0));

        while(!set.isEmpty()) {
            Pair rem = set.pollFirst(); // smallest dist node
            int node = rem.node;
            int distance = rem.dist;

            for(Pair it : adj.get(node)) {
                int adjNode = it.node;
                int edgeW = it.dist;

                if(distance + edgeW < dist[adjNode]) {

                    // If older record exists → REMOVE it
                    set.remove(new Pair(adjNode, dist[adjNode]));

                    // Update distance
                    dist[adjNode] = distance + edgeW;

                    // Insert updated value
                    set.add(new Pair(adjNode, dist[adjNode]));
                }
            }
        }

        return dist;
    }
}
