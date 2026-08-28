//https://leetcode.com/problems/number-of-ways-to-arrive-at-destination/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class numWaysToArriveDestination {
    class Pair {
        int node;
        long weight;
        public Pair(int node, long weight) {
            this.node = node;
            this.weight = weight;
        }
    }
    public int countPaths(int n, int[][] roads) {
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        int m = roads.length;

        // Undirected list hence two times
        for (int i = 0; i < m; i++) {
            adj.get(roads[i][0]).add(new Pair(roads[i][1], roads[i][2]));
            adj.get(roads[i][1]).add(new Pair(roads[i][0], roads[i][2]));
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> Long.compare(a.weight, b.weight));

        long[] dist = new long[n];
        int[] ways = new int[n];

        Arrays.fill(dist, Long.MAX_VALUE);
        Arrays.fill(ways, 0);

        dist[0] = 0;
        ways[0] = 1;

        pq.add(new Pair(0, 0L));
        final int MOD = (int) 1e9 + 7;

        while (!pq.isEmpty()) {
            Pair curr = pq.poll();
            int node = curr.node;
            long d = curr.weight;

            if (d > dist[node]) {
                continue;
            }
            for (Pair it : adj.get(node)) {

                int adjNode = it.node;
                long edW = it.weight;

                if (d + edW < dist[adjNode]) {
                    dist[adjNode] = d + edW;
                    pq.add(new Pair(adjNode, dist[adjNode]));
                    ways[adjNode] = ways[node];

                } else if (d + edW == dist[adjNode]) {
                    ways[adjNode] = (int) ((ways[adjNode] + (long) ways[node]) % MOD);
                }
            }
        }
        return ways[n - 1];
    }
}
