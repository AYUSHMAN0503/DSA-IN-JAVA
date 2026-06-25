//https://leetcode.com/problems/minimum-falling-path-sum/description/

import java.util.Arrays;

public class minFallingPathSUM {
    public int minPathSum(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] dp = new int[n][m];
        for(int[] row: dp){
            Arrays.fill(row, -1);
        }
        return helper(n-1, m -1, grid, dp);
    }
    static int helper(int i , int j, int[][]grid, int[][] dp){
        if(i == 0 && j == 0)return grid[0][0];
        if(i<0||j<0)return (int)1e9;
        if(dp[i][j]!=-1)return dp[i][j];
        int up = grid[i][j] + helper(i-1, j, grid, dp);
        int left = grid[i][j] + helper(i, j-1, grid, dp);
        return dp[i][j] = Math.min(up, left);
    }

    public int minPathSumTabu(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] dp = new int[n][m];

        for(int i =0; i<n; i++){
            for(int j =0; j<m; j++){
                if(i ==0 && j ==0){
                    dp[i][j] =  grid[i][j];
                    continue;
                }
                int up = Integer.MAX_VALUE;
                int left = Integer.MAX_VALUE;

                if(i>0) {
                    up = grid[i][j] + dp[i-1][j];
                }
                if(j>0){
                    left = grid[i][j] + dp[i][j-1];
                }
                dp[i][j] = Math.min(up,left);

            }
        }
        return dp[n-1][m-1];
    }

    public int minFallingPathSumSO(int[][] matrix) {
        int n = matrix.length;
        int[] prev = new int[n];
        // BASE CASE: first row
        for (int j = 0; j < n; j++) {
            prev[j] = matrix[0][j];
        }
        // build row by row
        for (int i = 1; i < n; i++) {
            int[] curr = new int[n];

            for (int j = 0; j < n; j++) {

                int up = prev[j];

                int leftDiagonal = (j > 0)
                        ? prev[j - 1]
                        : (int) 1e9;

                int rightDiagonal = (j < n - 1)
                        ? prev[j + 1]
                        : (int) 1e9;

                curr[j] = matrix[i][j]
                        + Math.min(up, Math.min(leftDiagonal, rightDiagonal));
            }
            prev = curr; // move down
        }
        // answer is min in last row
        int ans = Integer.MAX_VALUE;
        for (int val : prev) {
            ans = Math.min(ans, val);
        }
        return ans;
    }


}
