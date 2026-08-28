//https://leetcode.com/problems/cheapest-flights-within-k-stops/

import java.util.ArrayList;
import java.util.*;

public class cheapestFlights { // adjNode aur uska edge weight
    class Pair{
        int first;
        int second;
        public Pair(int first,int second){
            this.first = first; // first is destination node
            this.second = second; // second is flight cost
        }
    }
    class Tuple { // stops, node, cost
        int first, second, third;
        Tuple(int first, int second, int third) {
            this.first = first;
            this.second = second;
            this.third = third;
        }
    }
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        int m = flights.length;
        for (int i = 0; i < m; i++) {
            adj.get(flights[i][0]).add(new Pair(flights[i][1], flights[i][2]));
        }
        //Create a queue which stores the node and their distances from the source in the form of {stops, {node, dist}} with ‘stops’ indicating the no. of nodes between src and current node.

        Queue<Tuple> q = new LinkedList<>();
        q.add(new Tuple(0,src,0));

        int[] dist = new int[n];
        for (int i = 0; i < n; i++) {
            dist[i] = (int)(1e9);
        }
        dist[src] = 0;
        while(!q.isEmpty()){
            Tuple it = q.poll();
            int stops = it.first;
            int node = it.second;
            int cost = it.third;

            if(stops>k) continue;
            for(Pair iter: adj.get(node)){
                int adjNode = iter.first;
                int edW = iter.second;

                // We only update the queue if the new calculated dist is
                // less than the prev and the stops are also within limits.
                if(cost + edW < dist[adjNode] && stops<=k){
                    dist[adjNode] = cost + edW;
                    q.add(new Tuple(stops+1, adjNode, cost+edW));
                }
            }
        }
        if(dist[dst] == (int)(1e9)){
            return -1;
        }  else return dist[dst];
    }
}
