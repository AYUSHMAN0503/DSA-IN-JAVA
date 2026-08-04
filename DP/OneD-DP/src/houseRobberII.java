//https://leetcode.com/problems/house-robber-ii/description/

import java.util.Arrays;

public class houseRobberII {
    //memo
    public int robMemo(int[] nums){
        int n = nums.length;
        if(n ==0)return 0;
        if(n == 1)return nums[0];
        int[] dp1 = new int[n];
        int[] dp2 = new int[n];
        Arrays.fill(dp1, -1);
        Arrays.fill(dp2, -1);
        //0 to n-2
        int case1 = robmemoCaseOne(n-2,nums,dp1);
        // 1 to n-1
        int case2 = robMemoCaseTwo(n-1, nums,dp2);
        return Math.max(case1, case2);
    }
    public int robmemoCaseOne(int ind, int[] nums, int[] dp){
        if(ind<0) return 0;
        if(ind == 0) return nums[0];
        if(dp[ind] != -1) return dp[ind];

        int pick = nums[ind] + robmemoCaseOne(ind-2, nums,dp);
        int notPick = 0 + robmemoCaseOne(ind-1, nums, dp);
        return dp[ind] =  Math.max(pick, notPick);
    }
    public int robMemoCaseTwo(int ind, int[] nums, int[] dp){
        if(ind<1) return 0;
        if(ind == 0) return 0;
        if(ind == 1) return nums[1];
        if(dp[ind] != -1) return dp[ind];
        int pick = nums[ind] + robMemoCaseTwo(ind-2, nums,dp);
        int notPick = 0 + robMemoCaseTwo(ind-1, nums, dp);
        return dp[ind] =  Math.max(pick, notPick);
    }
    //tabulation
    public int robTab(int[] nums){
        int n = nums.length;
        if(n==0) return 0;
        if(n==1) return nums[0];
        //case 1 = 0 to n-2
        int case1 = logic(nums,0,n-2);
        int case2 = logic(nums, 1, n-1);
        return Math.max(case1, case2);
    }
    public int logic(int[] nums, int start, int end){
        int len = end - start + 1;
        if(len == 1) return nums[start];

        int[]dp = new int[len];
        dp[0] = nums[start];
        dp[1] = Math.max(nums[start], nums[start+1]);

        for (int i =2; i<len; i++){
            int pick = nums[start + i] + dp[i-2];
            int notPick = dp[i-1];
            dp[i] = Math.max(pick, notPick);
        }
        return dp[len-1];
    }
    public int rob(int[] nums) {
        int n = nums.length;
        if(n==0) return 0;
        if(n==1) return nums[0];
        int rob1 = robHouse(nums, 0, n-2);
        int rob2 = robHouse(nums, 1, n-1);
        return Math.max(rob1, rob2);
    }
    private int robHouse(int[] nums, int start, int end){
        int n = nums.length;
        int prev = nums[start];
        int prev2 = 0;
        for (int i = start+1; i <= end; i++) {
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
