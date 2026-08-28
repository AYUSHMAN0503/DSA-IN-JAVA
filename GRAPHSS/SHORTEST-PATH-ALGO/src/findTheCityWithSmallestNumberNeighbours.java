//https://leetcode.com/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/

import java.util.Arrays;

public class findTheCityWithSmallestNumberNeighbours {
    public int findTheCity(int n, int[][] edges, int distanceThreshold){
        int[][] dist = new int[n][n]; //stores distances
        for (int i = 0; i < n; i++) {
            for(int j =0; j<n; j++){
                dist[i][j] = (int)1e9;
            }
            dist[i][i] = 0;
        }
        //now fill edge weights
        for(int[] e: edges){
            int u = e[0];
            int v= e[1];
            int w = e[2];
            dist[u][v] = w;
            dist[v][u] = w;
        }
        // step 3: floyd warshall
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if(dist[i][k] + dist[k][j] <dist[i][j]){
                        dist[i][j] = dist[i][k]+dist[k][j];
                    }
                }
            }
        }
        //s4 : count which city has fewest reachable neighbours
        int minR = Integer.MAX_VALUE; //minimum reachable cities
        int bestCity = -1;

        for (int city = 0; city < n; city++) {
            int cnt = 0;
            for(int nieghbourCity=0; nieghbourCity<n; nieghbourCity++){
                if(dist[city][nieghbourCity]<=distanceThreshold){
                    cnt++;
                }
            }
            if(cnt<=minR){
                minR = cnt;
                bestCity = city;
            }
        }
        return bestCity;

    }
}
