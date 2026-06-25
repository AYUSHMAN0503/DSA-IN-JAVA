//https://www.geeksforgeeks.org/problems/longest-bitonic-subsequence0824/1

import java.util.Arrays;

public class bitonicSubsequence {
    public static int LongestBitonicSequence(int n, int[] nums) {
        if(n==0) return 0;
        int[] dp1 = new int[n];
        int[] dp2 = new int[n];
        Arrays.fill(dp1, 1);
        Arrays.fill(dp2, 1);
        //left to right direction
        for (int i = 0; i<n; i++){
            for (int prev = 0; prev<i; prev++){
                if(nums[prev] < nums[i]){
                    dp1[i] = Math.max(dp1[i], 1 + dp1[prev]);
                }
            }
        }
        // rifht to left
        for (int i = n - 1; i >= 0; i--) {
            for (int next = n - 1; next > i; next--) { // next would be to the right of i
                if (nums[next] < nums[i]) { // nums[next] smaller means decreasing
                    dp2[i] = Math.max(dp2[i], 1 + dp2[next]);
                }
            }
        }
        int ans = 0;
        for (int i = 0; i < n; i++) {
            if(dp1[i]>1 && dp2[i]>1){
                ans = Math.max(ans, dp1[i] + dp2[i] -1);
            }
        }
        return ans;
    }
}
