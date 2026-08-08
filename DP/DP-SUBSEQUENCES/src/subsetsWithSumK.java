//https://www.geeksforgeeks.org/problems/perfect-sum-problem5633/1

import java.util.Arrays;

public class subsetsWithSumK {
    static int MOD = 1000000007;
    public int perfectSum(int[] nums, int target) {
        int n = nums.length;
        int[][] dp = new int[n][target+1];
        for(int[] row : dp){
            Arrays.fill(row, -1);
        }
        return solve(n-1, target, nums,dp);
    }
    private int solve(int ind, int target, int[] nums, int[][] dp){
        if(ind == 0) {
            // Two ways: take 0 or don't take 0
            if (target == 0 && nums[0] == 0)
                return 2;
            // Either don't take anything (target == 0)
            // or take arr[0] if it equals target
            if (target == 0 || nums[0] == target)
                return 1;
            return 0;
        }
        //if already counted.
        if(dp[ind][target] != -1) return dp[ind][target];

        int notTake = solve(ind-1, target, nums, dp);
        int take = 0;
        if(nums[ind]<= target){
            take = solve(ind-1, target-nums[ind], nums,dp);
        }
        return dp[ind][target] = (take+notTake) % MOD;
    }
}
