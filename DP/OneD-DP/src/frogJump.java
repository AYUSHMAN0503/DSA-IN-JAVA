//https://www.geeksforgeeks.org/problems/geek-jump/1

import java.util.Arrays;

public class frogJump {
    // tabulation with space optimization.....
    int minCostSpaceOptimization(int[] height){
        int n = height.length;
        int prev1 = 0;
        int prev2 = 0;

        for (int i = 1; i <n ; i++) {
            int oneStep = prev1 + Math.abs(height[i] -  height[i-1]);
            int twoStep = Integer.MAX_VALUE;
            if(i>1){
                twoStep = prev2 + Math.abs(height[i]- height[i-2]);
            }
            int curr = Math.min(oneStep,twoStep);
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
    public static int frogJumptabu(int[] height) {
        int n = height.length;
        int[] dp = new int[n];
        dp[0] = 0;

        for (int i = 1; i < n; i++) {
            int oneStep = dp[i - 1] + Math.abs(height[i] - height[i - 1]);
            int twoStep = Integer.MAX_VALUE;
            if (i > 1)
                twoStep = dp[i - 2] + Math.abs(height[i] - height[i - 2]);
            dp[i] = Math.min(oneStep, twoStep);
        }

        return dp[n - 1];
    }

    //memo
    public int frogJumpMemo(int[] height){
        if(height == null || height.length == 0) return 0;
        int n = height.length;
        int[] dp = new int[n];
        Arrays.fill(dp, -1);
        return frogMemoRecurse(n-1, height, dp);
    }
    public int frogMemoRecurse(int ind, int[] height, int[] dp){
        if(ind == 0) return 0;
        if(dp[ind] == -1) return dp[ind];
        int twoStep = Integer.MAX_VALUE;
        int oneStep = frogMemoRecurse(ind-1, height, dp) + Math.abs(height[ind]- height[ind-1]);
        if(ind>1) twoStep = frogMemoRecurse(ind-2,height, dp) + Math.abs(height[ind]-height[ind-2]);

        dp[ind] = Math.min(oneStep,twoStep);
        return dp[ind];
    }

}

