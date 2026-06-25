// https://leetcode.com/problems/shortest-path-in-binary-matrix/description/

import java.util.Arrays;
import java.util.PriorityQueue;

public class shortestPathBinaryMaze {
    class tuple{
        int first, second, third;
        tuple(int first, int second, int third){
            this.first = first;
            this.second = second;
            this.third = third;
        }

    }
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if(grid[0][0] == 1 || grid[n-1][n-1] == 1) return -1; //starting or ending cell is blocked
        int[][] dist = new int[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], (int)1e9);
        }
        // Min-Heap Dijkstra style (distance, row, col)
        PriorityQueue<tuple> pq = new PriorityQueue<>((a,b) -> a.first - b.first);
        dist[0][0] = 1;
        pq.add(new tuple(1,0,0));
        // 8 directional movement
        int[] dr = {-1,-1,-1,0,0,1,1,1};
        int[] dc = {-1,0,1,-1,1,-1,0,1};

        while(!pq.isEmpty()){
            tuple t = pq.poll();
            int dis = t.first;
            int r = t.second;
            int c = t.third;
            // if reached destination return
            if(r == n-1 && c == n-1) return dis;
            for(int i = 0; i < 8; i++){
                int nr = r + dr[i];
                int nc = c + dc[i];

                // Valid cell and open (0 means free)
                if(nr >= 0 && nr < n && nc >= 0 && nc < n && grid[nr][nc] == 0){
                    if(dis + 1 < dist[nr][nc]){ //initial inifinity hoga dist array mai.
                        dist[nr][nc] = dis + 1;
                        pq.add(new tuple(dis + 1, nr, nc));
                    }
                }
            }
        }
        return -1;
    }
}
