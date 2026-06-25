//https://leetcode.com/problems/partition-array-into-two-arrays-to-minimize-sum-difference/description/

import java.util.Arrays;
class Solution{
    // this one is for lc if only array contains positive values
    public int minimumDifference(int[] nums) {
        int n = nums.length;
        int half = n / 2;
        int totalSum = 0;
        for(int x : nums) totalSum += x;
        // yahape half isiliye liya kyuki count dynamic hai, predetermined nii h;
        int[][][] dp = new int[n][totalSum + 1][half + 1];
        for(int[][] mat : dp)
            for(int[] row : mat)
                Arrays.fill(row, -1);
        // compute subset sums with EXACTLY half elements
        for (int s1 = 0; s1 <= totalSum; s1++) {
            helper(n - 1, s1, half, nums, dp);
        }
        int mini = Integer.MAX_VALUE;
        for (int s1 = 0; s1 <= totalSum; s1++) {
            if (dp[n - 1][s1][half] == 1) {
                int s2 = totalSum - s1;
                int diff = Math.abs(s1 - s2);
                mini = Math.min(mini, diff);
            }
        }
        return mini;
    }
    public boolean helper(int ind, int target, int count,
                          int[] arr, int[][][] dp) {
        if(count == 0)
            return target == 0;
        if(ind < 0)
            return false;
        if(dp[ind][target][count] != -1)
            return dp[ind][target][count] == 1;
        boolean notTaken = helper(ind - 1, target, count, arr, dp);
        boolean taken = false;
        if(arr[ind] <= target)
            taken = helper(ind - 1,target - arr[ind], count - 1, arr, dp);
        dp[ind][target][count] = (notTaken || taken) ? 1 : 0;
        return dp[ind][target][count] == 1;
    }
}

public class partitionArray {
    public int minimumDifference(int[] nums) {
        int n = nums.length;
        int totalSum = 0;
        for(int i = 0; i<n; i++){
            totalSum += nums[i];
        }
        int[][] dp = new int[n][totalSum+1];
        for(int[] row: dp){
            Arrays.fill(row, -1);
        }
        // compute subset sums for all targets from 0 to total sum.
        for (int i = 0; i <= totalSum ; i++) {
            helper(n-1, i, nums, dp);
        }
        int mini = Integer.MAX_VALUE;
        for (int s1 = 0; s1 <= totalSum; s1++) {
            if (dp[n - 1][s1] == 1) {
                // Calculate other subset sum and difference
                int s2 = totalSum - s1;
                int diff = Math.abs(s1 - s2);

                // Update minimum difference
                mini = Math.min(mini, diff);
            }
        }
        return mini;
    }
    public boolean helper(int ind, int target, int[] arr, int[][] dp) {//Can we form sum = target using elements from index 0 to ind?
        if (target == 0) return true;
        if (ind == 0) {
            return arr[0] == target;
        }
        if (dp[ind][target] != -1) {
            return dp[ind][target] == 1;
        }
        boolean notTaken = helper(ind - 1, target, arr, dp);
        boolean taken = false;
        if (arr[ind] <= target) {
            taken = helper(ind - 1, target - arr[ind], arr, dp);
        }
        dp[ind][target] = (notTaken || taken) ? 1 : 0;
        return dp[ind][target] == 1;
    }
}
