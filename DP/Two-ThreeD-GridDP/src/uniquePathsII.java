//https://leetcode.com/problems/unique-paths-ii/

import java.util.Arrays;

public class uniquePathsII {
    //tabu
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int n = obstacleGrid.length;
        int m = obstacleGrid[0].length;
        int[][] dp = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (obstacleGrid[i][j] == 1) {
                    dp[i][j] = 0;
                    continue;
                }
                if (i == 0 && j == 0) {
                    dp[i][j] = 1;
                    continue;
                }
                int up = 0;
                int left = 0;
                if (i > 0) up = dp[i - 1][j];
                if (j > 0) left = dp[i][j - 1];
                dp[i][j] = up + left;
            }
        }
        return dp[n-1][m-1];
    }
    //memo
    public int uniquePath(int[][] obstacleGrid){
        int n = obstacleGrid.length;
        int m = obstacleGrid[0].length;

        int[][] dp = new int[n][m];
        for (int [] row: dp) {
            Arrays.fill(row, -1);
        }
        return logic(n-1,m-1, obstacleGrid, dp);
    }
    static int logic(int i, int j, int[][] obstacleGrid, int[][] dp){
        if(i<0 || j<0||obstacleGrid[i][j] == 1) return 0;
        else if(i == 0 && j == 0) return 1;
        if(dp[i][j]!= -1) return dp[i][j];

        int left = logic(i,j-1,obstacleGrid, dp);
        int up  = logic(i-1, j , obstacleGrid,dp);
        return dp[i][j] = up+ left;
    }

}
