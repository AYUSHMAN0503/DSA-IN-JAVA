//https://leetcode.com/problems/number-of-longest-increasing-subsequence/

import java.util.Arrays;

class numberOfLIS {
    //use this one, this is much easier to understand
    public int findNumberOfLIS(int[] nums) {
        int n = nums.length;
        if (n == 0) return 0;
        int[] dp = new int[n];  // dp[i] = length of LIS ending at i
        int[] ct = new int[n];  // ct[i] = number of LIS ending at i
        Arrays.fill(dp, 1);
        Arrays.fill(ct, 1);
        int maxi = 1;
        for (int i = 0; i < n; i++) {
            for (int prev = 0; prev < i; prev++) {
                if (nums[prev] < nums[i]) {
                    if (dp[prev] + 1 > dp[i]) {
                        dp[i] = dp[prev] + 1;
                        ct[i] = ct[prev]; // inherit count
                    } else if (dp[prev] + 1 == dp[i]) {
                        ct[i] += ct[prev]; // add count
                    }
                }
            }
            maxi = Math.max(maxi, dp[i]);
        }
        int nos = 0;
        for (int i = 0; i < n; i++) {
            if (dp[i] == maxi) nos += ct[i];
        }
        return nos;
    }
    public int findNumberOfLISMEMO(int[] nums){
        int n = nums.length;
        if(n == 0) return 0;
        int[] dp = new int[n]; // dp[i] = length of lis ending at index i
        int[] ct = new int[n]; // number of lis of length dp[i] ending at index i
        Arrays.fill(dp, -1);
        Arrays.fill(ct, 1);

        int maxi = 0;
        for(int i =0; i<n; i++){
            maxi = Math.max(maxi, helper(i, nums, dp, ct));
        }
        int nos = 0;
        for(int i =0; i<n; i++){
            if(dp[i] == maxi){
                nos += ct[i];
            }
        }
        return nos;
    }
    static int helper(int i, int[] nums, int[] dp, int[] ct){
        if(dp[i] != -1){
            return dp[i];
        }
        // every element itself forms lis of length 1
        dp[i] = 1;
        ct[i] = 1;
        for(int prev = 0; prev<i; prev++){
            if(nums[prev]<nums[i]){
                int prevLength = helper(prev, nums, dp, ct);
                //found a longer lis
                if(prevLength +1 > dp[i]){
                    dp[i] = prevLength + 1;
                    ct[i] = ct[prev];
                }
                //found another lis of the same max length
                else if (prevLength + 1 == dp[i]){
                    ct[i] += ct[prev];
                }
            }
        }
        return dp[i];
    }



}
