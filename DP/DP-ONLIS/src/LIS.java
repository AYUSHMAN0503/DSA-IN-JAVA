//https://leetcode.com/problems/longest-increasing-subsequence/

import java.util.Arrays;

public class LIS {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[][] dp = new int[n][n+1];
        for(int[] row : dp){
            Arrays.fill(row, -1);
        }
        return helper(0,-1,nums, dp);
    }
    static int helper(int ind, int prevInd, int[] nums, int[][] dp){
        if(ind == nums.length -1){
            if(prevInd == -1 || nums[prevInd] <nums[ind])return 1;
            return 0;
        }
        if(dp[ind][prevInd+1] != -1) return dp[ind][prevInd+1];

        int notTake = helper(ind+1, prevInd, nums, dp);
        int take = 0;
        if(prevInd == -1){ // no element chosen till now
            take = 1 + helper(ind+1, ind, nums, dp);
        } else if(nums[ind]>nums[prevInd]){
            take =1+ helper(ind+1,ind,nums,dp);
        }
        return dp[ind][prevInd+1] = Math.max(notTake, take);
    }
    public int lengthOfLIStabu(int[] nums){
        int n = nums.length;
        int[][] dp = new int[n+1][n+1];
        // base cases
        for(int ind = n-1; ind>=0; ind--){
            for (int prevInd = ind-1; prevInd >= -1; prevInd --){
                int length = 0 + dp[ind+1][prevInd+1];
                if(prevInd == -1 || nums[ind]>nums[prevInd]){
                    length = Math.max(length, 1+dp[ind+1][ind+1]);
                }
                dp[ind][prevInd+1] = length;
            }
        }
        return dp[0][0];
    }
    public int lengthOfLISso(int[] nums){
        int n = nums.length;
        int[] curr = new int[n+1];
        int[] ahead = new int[n+1];
        for (int ind = n-1; ind>=0; ind--){
            for (int prevInd = ind-1; prevInd>=-1; prevInd--){
                int length = ahead[prevInd+1];
                if(prevInd == -1 || nums[ind]>nums[prevInd]){
                    length = Math.max(length, 1 + ahead[ind+1]);
                }
                curr[prevInd+1] = length;
            }
            ahead = curr.clone();
        }
        return ahead[0];
    }
}
