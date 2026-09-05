//https://www.geeksforgeeks.org/problems/longest-bitonic-subsequence0824/1

import java.util.Arrays;

public class bitonicSubsequence {
    public static int LongestBitonicSequence(int n, int[] nums){
        if(n == 0) return 0;
        int[] dp1 = new int[n]; // longest increasing subseq ending at i
        int[] dp2 = new int[n]; // longest decreasing subseq ending at i
        Arrays.fill(dp1, -1);
        Arrays.fill(dp2, -1);
        for (int i = 0; i < n; i++) {
            getIncreasing(i, nums, dp1);
        }
        for(int i = n-1; i>=0; i--){
            getDecreasing(i, nums, dp2);
        }
        int ans = 0;
        for(int i = 0; i<n; i++){
            if(dp1[i]>1 && dp2[i] >1){
                ans = Math.max(ans, dp1[i]+dp2[i] -1 );
            }
        }
        return ans;
    }
    static int getIncreasing(int i, int[] nums, int[] dp1){
        if(dp1[i] != -1){
            return dp1[i];
        }
        int best = 1;
        for(int prev = 0; prev<i; prev++){
            if(nums[prev]<nums[i]){
                best = Math.max(best, 1+ getIncreasing(prev, nums, dp1));
            }
        }
        return dp1[i]= best;
    }
    static int getDecreasing(int i, int[] nums, int[] dp2){
        if(dp2[i] != -1){
            return dp2[i];
        }
        int best = 1;
        for(int next = i+1; next<nums.length; next++){
            if(nums[next]<nums[i]){
                best = Math.max(best, 1+ getDecreasing(next,nums, dp2));
            }
        }
        return dp2[i] = best;
    }

    public static int LongestBitonicSequenceTab(int n, int[] nums) {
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
