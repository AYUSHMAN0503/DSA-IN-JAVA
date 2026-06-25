//https://leetcode.com/problems/number-of-ways-to-arrive-at-destination/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class numWaysToArriveDestination {
    class Pair{
        long dist;
        int node;
        public Pair(long dist, int node){
            this.dist = dist;
            this.node = node;
        }
    }
    public int countPaths(int n, int[][] roads){
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        for (int i = 0; i < roads.length; i++) {
            int u = roads[i][0];
            int v = roads[i][1];
            int w = roads[i][2];
            adj.get(u).add(new Pair(w, v));
            adj.get(v).add(new Pair(w, u));
        }
        // s2: dijkstra use long distances
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> Long.compare(a.dist,b.dist));
        long[] dist = new long[n];
        int[] ways = new int[n];
        Arrays.fill(dist, Long.MAX_VALUE);
        Arrays.fill(ways, 0);
        dist[0] =0;
        ways[0] = 1;
        pq.add(new Pair(0L, 0));

        final int MOD = (int)(1e9 + 7);

        //dijkstra
        while(!pq.isEmpty()){
            Pair curr = pq.poll();
            long d = curr.dist;
            int node = curr.node;
            // if this is a stale entry (we already found a better distance), skip
            if (d > dist[node]) continue;
            for(Pair it: adj.get(node)){
                int adjNode = it.node;
                long edW = it.dist;

                if(d + edW<dist[adjNode]){
                    dist[adjNode] = d + edW;
                    pq.add(new Pair(d+edW, adjNode));
                    ways[adjNode] = ways[node];
                } else if (d + edW == dist[adjNode]){
                    ways[adjNode] = (int)((ways[adjNode] + (long)ways[node]) % MOD);
                }
            }
        }
        return ways[n-1] % MOD;
    }
}
