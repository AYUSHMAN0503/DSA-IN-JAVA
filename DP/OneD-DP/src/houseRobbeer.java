//https://leetcode.com/problems/house-robber/

import java.util.Arrays;

public class houseRobbeer{
    public int rob(int[] nums){
        int n = nums.length;
        int prev = nums[0];
        int prev2 = 0;
        for (int i = 1; i < n; i++) {
            int pick = nums[i];
            if(i>1) pick+= prev2;

            int nonPick= prev;

            int curr = Math.max(pick, nonPick);
            prev2 = prev;
            prev = curr;
        }
        return prev;
    }

}


//memoization
//public class houseRobbeer {
//    public int rob(int[] nums) {
//        int n = nums.length;
//        if(n==0) return 0;
//        int[] dp = new int[n];
//        Arrays.fill(dp, -1);
//        return solveUtil(n-1, nums, dp);
//    }
//    private int solveUtil(int ind, int[] nums, int[] dp){
//        if(ind < 0) return 0;
//        if(ind == 0) return nums[0];
//        if(dp[ind] != -1) return dp[ind];
//
//        int pick = nums[ind] +  solveUtil(ind-2, nums, dp);
//        int nonPick = 0 + solveUtil(ind-1, nums, dp);
//        return dp[ind] = Math.max(pick, nonPick);
//    }
//
//}

// tabulation
/*class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 0) return 0;
        if (n == 1) return nums[0];

        int[] dp = new int[n];

        // Base cases
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);

        // Fill dp table
        for (int i = 2; i < n; i++) {
            int pick = nums[i] + dp[i - 2];
            int notPick = dp[i - 1];
            dp[i] = Math.max(pick, notPick);
        }

        return dp[n - 1];
    }
}
*/

