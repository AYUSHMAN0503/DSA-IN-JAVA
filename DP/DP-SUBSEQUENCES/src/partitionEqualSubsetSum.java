//https://leetcode.com/problems/partition-equal-subset-sum/description/

import java.util.Arrays;

public class partitionEqualSubsetSum {
    public boolean canPartition(int[] nums){
        int n = nums.length;
        int totalSum = 0;
        for(int num: nums) totalSum += num;
        if(totalSum %2 != 0 ) return false;
        int target = totalSum/2;
        int[][]dp = new int[n][target+1];
        for(int[] row : dp){
            Arrays.fill(row, -1);
        }
        return helper(n-1, target, nums,dp);
    }
    static boolean helper(int ind, int sum, int[]nums, int[][] dp){
        if(sum == 0)return true;
        if(ind == 0) return nums[0] == sum;
        if(dp[ind][sum] != -1) return dp[ind][sum] ==1;

        boolean notTake = helper(ind-1,sum,nums,dp);
        boolean take = false;
        if(sum>nums[ind]){
            take = helper(ind-1,sum-nums[ind],nums,dp);
        }
        dp[ind][sum] = (take || notTake)?1:0; //// Convert the boolean result (take || notTake) into 1 (true) or 0 (false) for memoization.
        return dp[ind][sum] == 1;
    }
    public boolean canPartitionTabulation(int[] nums){
        int n = nums.length;
        int totalSum = 0;
        for(int num:nums) totalSum += num;
        if(totalSum % 2 != 0) return false;
        int target = totalSum/2;
        boolean[][] dp = new boolean[n][target+1];

        for (int i = 0; i < n; i++) {
            dp[i][0] = true;
        }
        if(nums[0]<= target){
            dp[0][nums[0]] = true;
        }
        for (int ind = 1; ind < n; ind++) {
            for (int sum = 1; sum<= target; sum++) {
                boolean notTake = dp[ind-1][sum];
                boolean take = false;
                if(nums[ind]<=sum){
                    take = dp[ind-1][sum-nums[ind]];
                }
                dp[ind][sum] = notTake || take;
            }
        }
        return dp[n-1][target];
    }
}
