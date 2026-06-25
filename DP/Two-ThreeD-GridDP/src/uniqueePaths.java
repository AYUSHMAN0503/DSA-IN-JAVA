import java.util.Arrays;

public class uniqueePaths {
    // space optimization
    static int countWays(int m, int n) {
        // Create a 2D DP array to store the results
        int[] prev = new int[n];
        for (int i = 0; i < m; i++) {
            int[] temp = new int[n];
            for (int j = 0; j < n; j++) {
                if(i==0 && j==0){
                    temp[j] = 1;
                    continue;
                }
                int up =0;
                int left = 0;
                if(i>0) up = prev[j];
                if(j>0) left = temp[j-1];
                temp[j] = up+left;
            }
            prev =temp;
        }
        return prev[n-1];

    }
    public int uniquePathsMemo(int m, int n){
        int[][] dp = new int[m][n];
        for(int[] row: dp){
            Arrays.fill(row,-1);
        }
        return countWays(m-1,n-1,dp);
    }
    static int countWays(int i, int j, int[][]dp){
        if(i==0&&j==0) return 1;
        if(i<0 || j<0) return 0;

        if(dp[i][j] != -1 )return dp[i][j];
        int up = countWays(i-1,j,dp);
        int left = countWays(i, j-1,dp);
        return dp[i][j] = up+left; //we need to store both since we need to find sum
    }
    public int uniquePathsTabu(int m, int n) {
        int[][] dp = new int[m][n];
        for(int i =0; i<m; i++){
            for(int j = 0; j<n; j++){
                if(i == 0 && j ==0){
                    dp[i][j] = 1;
                    continue;
                }
                int up  = 0;
                int left = 0;
                if(i>0) up = dp[i-1][j];
                if(j>0) left = dp[i][j-1];
                dp[i][j] = up+left;
            }
        }
        return dp[m-1][n-1];
    }
}
