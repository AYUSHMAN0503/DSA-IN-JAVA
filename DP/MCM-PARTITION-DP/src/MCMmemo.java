import java.util.Arrays;

public class MCMmemo {
    public int memoizationMCM(int[] arr){
        int n = arr.length;
        int[][] dp = new int[n][n];
        for(int[] row: dp){
            Arrays.fill(row,-1);
        }
        int i = 1;
        int j = n-1;
        return f(arr, i ,j,dp);
    }
    static int f(int[]arr, int i , int j, int[][] dp){
        if(i == j) return 0 ; // base case : it means we only have one case, so no multiplication possible here
        if(dp[i][j] != -1) return dp[i][j];

        int mini = Integer.MAX_VALUE;
        // loop
        for(int k = i; k<=j-1; k++){
            int ans = f(arr, i,k,dp) + f(arr, k+1,j,dp) + arr[i-1]*arr[k]*arr[j];
            mini = Math.min(ans, mini);
        }
        return mini;
    }
}
