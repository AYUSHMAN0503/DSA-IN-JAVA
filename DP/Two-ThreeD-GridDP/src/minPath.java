import java.util.*;
//https://leetcode.com/problems/minimum-path-sum/description/

public class minPath {
    public int minPathSum(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] dp= new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if(i==0 && j ==0){
                    dp[i][j] = grid[i][j];
                } else{
                    int up = Integer.MAX_VALUE;
                    int left = Integer.MAX_VALUE;
                    if(i>0){
                        up = dp[i-1][j];
                    }
                    if(j>0){
                        left =dp[i][j-1];
                    }
                    dp[i][j] = grid[i][j] + Math.min(up,left);
                }
            }
        }
        return dp[n-1][m-1];
    }

    public int minPathSumMemoization(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] dp = new int[n][m];
        for(int[] row:dp){
            Arrays.fill(row, -1);
        }
        return logic(n-1, m-1, grid, dp);
    }
    private int logic(int i, int j, int[][] grid, int[][] dp) {
        if(i<0 || j<0) return (int)1e9;

        if(i == 0 && j == 0)return grid[0][0];
        if(dp[i][j] != -1) return dp[i][j];

        int left = grid[i][j] + logic(i, j-1, grid, dp);
        int up = grid[i][j] + logic(i-1, j, grid, dp);

        return dp[i][j] = Math.min(up,left);
    }
}
