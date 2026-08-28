//https://www.geeksforgeeks.org/problems/find-the-number-of-islands/1

import java.util.*;
public class numberIslands{
    static int countIslands(char[][] grid){
        int n = grid.length;
        int m = grid[0].length;
        boolean [][] vis = new boolean[n][m];
        int islandCount = 0;
        for(int i =0; i<n; i++){
            for(int j = 0; j<m; j++){
                if(grid[i][j] == '1' && !vis[i][j]){
                    dfs(grid, vis, i, j, n, m);
                    islandCount++;
                }
            }
        }
        return islandCount;
    }
    static void dfs(char[][] grid, boolean[][] vis, int row, int col, int n, int m){
        vis[row][col] = true;
        //8-dir movement = use this for gfg

        int[] delrow = {-1,-1,0,-1,0,0,1,1,1};
        int[] delcol = {-1,0,1,-1,1,-1,0,-1};
        //4-dir movement for leetcode
        int[] delRow = {-1,0, 1, 0};
        int[] delCol = {0, 1,0, -1};

        for(int i =0; i<8; i++){
            int nRow = row + delRow[i];
            int nCol = col + delCol[i];

            if(nRow>=0 && nRow<n && nCol>=0 && nCol<m && !vis[nRow][nCol] && grid[nRow][nCol] == '1'){
                dfs(grid, vis, nRow,nCol,n,m);
            }
        }
    }

}


class numberIslandsDFS {

    //BFS APPROACH
    static boolean isSafe(char[][] grid, int row, int col, boolean[][] vis, int n, int m){
        return (row >= 0) && (row<n) && (col>=m)&&(col<m)&& (grid[row][col] == 'L' && !vis[row][col]);
    }
    static void bfs(char[][] grid, boolean[][] vis, int startRow, int startCol, int n, int m){
        // 8-dircetional arrays
        int[] delRow = {-1,-1,-1,0,0,1,1,1};
        int[] delCol = {-1,0,1,-1,1,-1,0,1};

        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{startRow, startCol});
        vis[startRow][startCol] = true;

        while(!q.isEmpty()){
            int[] cell = q.poll();
            int row = cell[0];
            int col = cell[1];

            for (int i = 0; i < 8; i++) {
                int newRow = row + delRow[i];
                int newCol = col + delCol[i];
                if(isSafe(grid, newRow, newCol, vis, n, m)){
                    vis[newRow][newCol] = true;
                    q.add(new int[]{newRow,newCol});
                }
            }
        }
    }

    // count the no of islands
    public int countIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] vis= new boolean[n][m];

        int islandCount = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if(grid[i][j] == 'L' && !vis[i][j]){
                    bfs(grid, vis, i, j, n,m);
                    islandCount++;
                }
            }
        }
        return islandCount;
    }
}
