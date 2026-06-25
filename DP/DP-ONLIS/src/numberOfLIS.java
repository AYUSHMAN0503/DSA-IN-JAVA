//https://leetcode.com/problems/number-of-longest-increasing-subsequence/

import java.util.Arrays;

class numberOfLIS {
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
}
