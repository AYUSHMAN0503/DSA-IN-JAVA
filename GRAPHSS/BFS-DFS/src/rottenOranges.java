//https://leetcode.com/problems/rotting-oranges/description/
import java.io.*;
import java.util.*;
public class rottenOranges {
    static class Pair{
        int row;
        int col;
        int minT;

        Pair(int row, int col, int minT){
            this.row = row;
            this.col = col;
            this.minT = minT;
        }
    }
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[][] grid = new int[n][m];
        for(int i =0; i<n;i++){
            st = new StringTokenizer(br.readLine());

            for(int j =0; j<m; j++){
                grid[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        Queue<Pair> q = new LinkedList<>();
        int[][] vis = new int[n][m];
        int cntFresh = 0;
        for(int i =0; i<n; i++){
            for(int j =0; j<m; j++){
                if(grid[i][j] == 2){
                    q.add(new Pair(i,j,0));
                    vis[i][j] = 2;
                } else {
                    vis[i][j] = 0;
                }
                if(grid[i][j] == 1) cntFresh++;
            }
        }

        int tm = 0; //minTime
        int [] drow = {-1,0,+1,0};
        int[] dcol = {0,1,0,-1};
        int cnt = 0;
        while(!q.isEmpty()){
            int r = q.peek().row;
            int c = q.peek().col;
            int t = q.peek().minT;
            tm = Math.max(tm, t);
            q.remove();
            for(int i =0; i<4; i++){ // 4 because there are 4 directions
                int nrow = r+drow[i];
                int ncol = c+dcol[i];
                if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && vis[nrow][ncol] == 0 && grid[nrow][ncol] == 1){
                    q.add(new Pair(nrow, ncol, t+1));
                    vis[nrow][ncol] = 2;
                    cnt++;
                }
            }
        }
        if(cnt != cntFresh) {
            System.out.println(-1);
        } else {
            System.out.println(tm);
        }
    }
}
