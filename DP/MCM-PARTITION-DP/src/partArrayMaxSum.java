import java.util.*;

public class partArrayMaxSum {
    public int maxSumAfterPartitioning(int[] arr, int k){
        int n = arr.length;
        int[] dp = new int[n];
        Arrays.fill(dp, -1);
        return helper(0, arr, k, dp);
    }
    private int helper(int ind, int[] arr, int k, int[] dp){
        int n = arr.length;
        if(ind == n) return 0;
        if(dp[ind] != -1){
            return dp[ind];
        }
        int len = 0;
        int maxi = Integer.MIN_VALUE;
        int maxAns  = Integer.MIN_VALUE;
        for(int j = ind; j<Math.min(ind+k, n); j++){
            len++;
            maxi = Math.max(maxi, arr[j]);
            int sum = len * maxi + helper(j+1, arr, k, dp);
            maxAns = Math.max(maxAns,sum);
        }
        return dp[ind] = maxAns;
    }
    public int maxSumAfterPartitioningTabu(int[] arr, int k){
        int n = arr.length;
        int[] dp = new int[n+1];
        for(int ind = n-1; ind>=0; ind--){
            int len = 0;
            int maxi = Integer.MIN_VALUE;
            int maxAns = Integer.MIN_VALUE;
            for(int j = ind; j<Math.min(ind+k, n); ind++){
                len++;
                maxi = Math.max(maxi, arr[j]);
                int sum = len * maxi + dp[j+1];
                maxAns = Math.max(maxAns, sum);
            }
            dp[ind] = maxAns;
        }
        return dp[0];
    }
}
