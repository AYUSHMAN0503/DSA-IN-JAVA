//https://www.geeksforgeeks.org/problems/perfect-sum-problem5633/1

import java.util.Arrays;

public class subsetsWithSumK {
    public int perfectSum(int[] nums, int target) {
        int n = nums.length;
        int[][] dp = new int[n][target+1];
        for(int[] row : dp){
            Arrays.fill(row, -1);
        }
        return solve(n-1, target, nums,dp);
    }
    private int solve(int ind, int target, int[] nums, int[][] dp){
        if(target == 0) return 1; // we found a valid subset
        //if we are at nums 0, check have we reached the target or not.
        if(ind == 0) return nums[0] == target ? 1 : 0;
        //if already counted.
        if(dp[ind][target] != -1) return dp[ind][target];

        int notTake = solve(ind-1, target, nums, dp);
        int take = 0;
        if(nums[ind]<= target){
            take = solve(ind-1, target-nums[ind], nums,dp);
        }
        return dp[ind][target] = take+notTake;
    }
}
