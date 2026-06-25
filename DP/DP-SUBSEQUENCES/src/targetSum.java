//https://leetcode.com/problems/target-sum/description/

import java.util.Arrays;

public class  targetSum {
    public int findTargetSubWays(int[] nums, int target){
        int n = nums.length;
        int totalSum = 0; // find total sum of all nums in the array
        for(int num:nums) totalSum+= num;

        //edge cases
        if(totalSum - target < 0) return 0;
        if((totalSum - target) %2 != 0) return 0;
        /*s2 = the sum of the subset whose numbers get a - sign.
        If we can pick a subset with sum s2, the rest of the numbers automatically sum to P = totSum - s2, giving the required difference.*/
        int s2 = (totalSum - target)/2;
        int[][] dp = new int[n][s2+1];
        for (int[] row:dp){
            Arrays.fill(row,-1);
        }
        return helper(n-1, s2, nums,dp);
    }
    static int helper(int ind, int target, int[] nums, int[][] dp){
        if(ind == 0){
            if(target == 0 && nums[0] ==0) return 2; //Because if arr[0] = 0, you have two valid choices that both achieve the same target sum: take or notTake
            if(target == 0 || target == nums[0]) return 1;
            return 0;
        }
        if(dp[ind][target] != -1)return dp[ind][target];

        int notTake = helper(ind-1, target,nums, dp);
        int take = 0;
        if (nums[ind] <= target)
            take = helper(ind - 1, target - nums[ind], nums, dp);

        return dp[ind][target] = notTake + take; //we are counting the number of ways to reach target — not just checking if it’s possible.
    }

    public int findTargetSubWaysTabu(int[] nums, int target){
        int n = nums.length;
        int totalSum = 0;
        for(int num: nums) totalSum += num;
        //edge cases
        if(totalSum - target <0) return 0;
        if(totalSum-target %2 != 0) return 0;

        int s2 = (totalSum - target)/2; // N

        int[][] dp = new int[n][s2+1];
        //base cases
        if(nums[0] == 0){
            dp[0][0] = 2; // two ways +0 or -0
        } else {
            dp[0][0] = 1; // not taking nums[0]
        }
        if(nums[0] != 0 && nums[0] <= s2){
            dp[0][nums[0]] = 1; //Using just the first number, we can form the subset sum nums[0] in exactly 1 way — by taking it.
        }
        // table filling now
        for (int i = 1; i < n; i++) {
            for (int t = 0; t<=s2; t++){
                int notTake = dp[i-1][t];
                int take = 0;
                if(nums[i] <= t) {
                    take = dp[i-1][t-nums[i]];
                }
                dp[i][t] = notTake + take;
            }
        }
        return dp[n-1][s2];
    }

    public int findTargetSubWaysSpaceOptimized(int[] nums, int target){
        int n = nums.length;
        int totalSum = 0;
        for(int num: nums) totalSum += num;
        //edge cases
        if(totalSum - target  < 0) return 0;
        if((totalSum - target) %2 !=0) return 0;

        int s2 = (totalSum - target)/2;

        int[] prev = new int[s2+1]; // prev is storing the nums of way to make subset sum of t . prev[s2] will give us required ans
        int[] curr = new int[s2+1];

        //base cases
        if(nums[0] == 0){
            prev[0] =2; // +0 or -0
        } else {
            prev[0] = 1; // not take
        }
        if(nums[0] != 0 && nums[0] <= s2){
            prev[nums[0]] = 1; // take
        }
        // filling
        for (int  i = 1 ; i<n;i++){
            for (int t = 0; t <=s2 ; t++) {
                int notTake = prev[t];
                int take = 0;
                if(nums[i] <= t){
                    take = prev[t - nums[i]];
                }
                curr[t] = notTake + take;
            }
            prev = curr.clone();
        }
        return prev[s2];
    }

}
