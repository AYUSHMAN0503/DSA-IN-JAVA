import java.util.ArrayList;
import java.util.PriorityQueue;

public class nnetworkDelayTime {
    class Pair{
        int first;
        int second;
        Pair(int first,int second){
            this.first = first;
            this.second = second;
        }
    }
    public int networkDelayTime(int[][] times, int n, int k) {
        //build adj list
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        int m = times.length;
        //Whenever the problem's node numbers start at 1, subtract 1 to convert to array index.
        for (int i = 0; i < m; i++) {
            adj.get(times[i][0]-1).add(new Pair(times[i][1]-1, times[i][2]));
        }
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> a.first-b.first);
        pq.offer(new Pair(0,k-1)); // k is the starting point fellas

        int[] dist = new int[n];
        for (int i = 0; i < n; i++) {
            dist[i] = (int)(1e9);
        }
        dist[k-1] = 0;

        while(!pq.isEmpty()){
            Pair curr = pq.poll();
            int dis = curr.first;
            int node = curr.second;

            for(Pair iter: adj.get(node)){
                int adjNode = iter.first;
                int edW = iter.second;

                if(dis+edW < dist[adjNode]){
                    dist[adjNode] = dis + edW;
                    pq.offer(new Pair(dist[adjNode], adjNode));
                }
            }
        }
        int ans = 0;
        for (int i = 0; i <n ; i++) {
            if(dist[i] == (int)(1e9)){
                return -1;
            } else ans = Math.max(ans,dist[i]);
        }
        return ans;
    }
}
