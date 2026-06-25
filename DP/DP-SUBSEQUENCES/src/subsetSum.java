import java.util.*;

public class subsetSum {
    static Boolean isSubsetSum(int[] arr, int sum) {
        int n = arr.length;
        int[][] dp = new int[n][sum+1]; //That gives you a total of 5 possible target values: 0, 1, 2, 3, 4. So your DP array must have space to hold index 0 through 4, which means a total size of sum + 1.
        for(int[] row: dp){
            Arrays.fill(row, -1);
        }
        return subsetSumToK(n-1,sum,arr,dp);
    }
    static boolean subsetSumToK(int ind, int sum, int[] arr, int[][]dp){
        // base cases
        if(sum == 0)return true;
        if(ind == 0){
            return arr[0] == sum;
        }
        if(dp[ind][sum] != -1) return dp[ind][sum] == 1;
        //not taking
        boolean notTake = subsetSumToK(ind-1, sum,arr,dp);
        //taking
        boolean take = false;
        if(arr[ind]<=sum) {
            take = subsetSumToK(ind - 1, sum - arr[ind], arr, dp);
        }
        if(notTake || take){
            //“If ANY ONE WAY exists to form the sum, then it is possible.”
            dp[ind][sum] = 1;
        } else{
            dp[ind][sum] =0 ;
        }
        return dp[ind][sum] == 1;
    }
    static Boolean subsetSumToTabulation(int[] arr, int sum){
        int n = arr.length;
        boolean[][] dp = new boolean[n][sum+1];
        //base cases:
        for (int i = 0; i < n; i++) {
            dp[i][0] = true;
        }
        if(arr[0]<=sum){
            dp[0][arr[0]] = true;
        }
        for(int ind = 1; ind<n; ind++){
            for (int target = 1; target<=sum;target++){
                boolean notTake = dp[ind-1][target];

                boolean take = false;
                if(arr[ind]<=target){
                    take = dp[ind-1][target-arr[ind]];
                }
                dp[ind][target] = notTake||take;
            }
        }
        return dp[n-1][sum];
    }
    static Boolean subsetSumSpaceOptimized(int[]arr, int sum) {
        int n = arr.length;
        boolean[] prev = new boolean[n + 1];
        boolean[] curr = new boolean[n + 1];

        // base case
        prev[0] = true;
        if (arr[0] <= sum) prev[arr[0]] = true;
        for (int ind = 1; ind < n; ind++) {
            curr[0] = true; // We can always make sum = 0

            for (int target = 1; target <= sum; target++) {
                boolean notTake = prev[target];

                boolean take = false;
                if (arr[ind] <= target) {
                    take = prev[target - arr[ind]];
                }

                curr[target] = notTake || take;
            }
            prev = curr.clone();
        }
        return prev[sum];
    }
}
