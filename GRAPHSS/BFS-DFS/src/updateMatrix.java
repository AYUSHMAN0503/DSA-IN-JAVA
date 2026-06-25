//https://leetcode.com/problems/01-matrix/

import java.util.LinkedList;
import java.util.Queue;

public class updateMatrix {
    static class Pair{
        int row; int col; int dist;
        Pair(int row, int col, int dist){
            this.row= row;
            this.col =col;
            this.dist = dist;
        }
    }
    //use multi source bfs
    public int[][] updateMatrix(int[][] mat){
        int n = mat.length;
        int m =  mat[0].length;
        int[][] vis = new int[n][m];
        int[][] dis = new int[n][m];
        Queue<Pair> q= new LinkedList<>();
        for(int i =0; i<n;i++){
            for(int j =0; j<m;j++){
                if(mat[i][j] == 0){
                    q.add(new Pair(i,j,0));
                    vis[i][j] = 1;
                } else vis[i][j] = 0;
            }
        }
        int[] drow = {-1,0,+1,0};
        int[] dcol = {0,1,0,-1};

        while(!q.isEmpty()){
            Pair node = q.poll();
            int r = node.row;
            int c = node.col;
            int steps = node.dist;

            dis[r][c] = steps;

            for(int i =0; i<4; i++){
                int nrow = r + drow[i];
                int ncol = c + dcol[i];

                if(nrow>=0 && nrow<n && ncol<m && ncol>=0 && vis[nrow][ncol] == 0){
                    vis[nrow][ncol] = 1;
                    q.add(new Pair(nrow,ncol,steps+1));
                }
            }
        }
        return dis;
    }
}
