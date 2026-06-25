import java.util.*;

public class Prims {

    static class Pair {
        int node;
        int wt;
        Pair(int wt, int node) {
            this.wt = wt;
            this.node = node;
        }
    }

    static int spanningTree(int V, ArrayList<ArrayList<Pair>> adj) {
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> a.wt - b.wt);
        int[] vis = new int[V];
        pq.add(new Pair(0, 0));

        int sum = 0;
        while (!pq.isEmpty()) {
            Pair p = pq.poll();
            int node = p.node;
            int weight = p.wt;

            if (vis[node] == 1) continue;
            vis[node] = 1;
            sum += weight;

            for (Pair it : adj.get(node)) {
                int adjNode = it.node;
                int edW = it.wt;
                if (vis[adjNode] == 0) {
                    pq.add(new Pair(edW, adjNode));
                }
            }
        }
        return sum;
    }
}
