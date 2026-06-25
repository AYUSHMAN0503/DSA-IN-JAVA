//https://leetcode.com/problems/number-of-enclaves/

public class numberEnclaves {
    public int numEnclaves(int[][] grid) {
        int n = grid.length;
        if(n==0) return 0;
        int m = grid[0].length;
        int cnt = 0;
        //up, right, down, left..
        int[] delrow = {-1,0,+1,0};
        int[] delcol = {0,+1,0,-1};
        int[][] vis = new int[n][m];
        for (int j = 0; j < m; j++) {
            if(grid[0][j] == 1 && vis[0][j] == 0){
                dfs(grid, 0,j,vis, delrow, delcol);
            }
            if(grid[n-1][j] == 1 && vis[n-1][j] == 0){
                dfs(grid, n-1,j, vis, delrow, delcol);
            }
        }
        for (int i = 0; i < n; i++) {
            if(grid[i][0] == 1 && vis[i][0] == 0){
                dfs(grid, i,0,vis, delrow, delcol);
            }
            if(grid[i][m-1] == 1 && vis[i][m-1] == 0){
                dfs(grid, i,m-1, vis, delrow, delcol);
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j<m; j++){
                if(grid[i][j] == 1 && vis[i][j] == 0){
                    cnt++;
                }
            }
        }
        return cnt;
    }
    public void dfs(int[][] grid, int row, int col, int[][] vis, int[] delrow, int[] delcol){
        vis[row][col] = 1;
        int n = grid.length;
        int m = grid[0].length;
        for (int i = 0; i < 4; i++) {
            int nrow = row + delrow[i];
            int ncol = col + delcol[i];

            if(nrow>=0 && nrow<n && ncol>=0 && ncol <m && vis[nrow][ncol] == 0 && grid[ nrow][ncol] == 1){
                dfs(grid, nrow, ncol, vis, delrow,delcol);
            }
        }
    }
}
