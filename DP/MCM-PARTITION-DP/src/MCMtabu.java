import java.util.Arrays;

public class MCMtabu {
    static int tabu(int[] arr){
        int n = arr.length;
        int[][] dp = new int[n][n];

        for(int[] row: dp){
            Arrays.fill(row, -1);
        }
        for(int i = 1; i<n; i++){
            dp[i][i] = 0;
        }

        // filling using bottom up
        for (int i = n-1; i >= 1; i--) {
            for (int j = i+1; j < n; j++) {
                int minOps = Integer.MAX_VALUE;

                for (int k = i; k <= j-1 ; k++) {
                    int operations = dp[i][k] + dp[k+1][j] + arr[i-1]*arr[k]*arr[j];
                    minOps = Math.min(operations, minOps);
                }
                dp[i][j] = minOps;
            }
        }
        return dp[1][n-1];
    }
}
