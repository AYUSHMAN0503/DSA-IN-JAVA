//https://leetcode.com/problems/last-stone-weight-ii/submissions/2205367788/
class lastStoneWeightII {
    public int lastStoneWeightII(int[] stones) {
        int n = stones.length;
        int sum = 0;
        for(int num : stones) {
            sum += num;
        }
        int target = sum / 2;
        Integer[][] dp = new Integer[n][target + 1];
        int s1 = logic(n-1, target, stones, dp);
        return sum - 2 * s1;
    }

    static int logic(int ind, int target, int[] stones, Integer[][] dp) {
        if(ind == 0) {
            if(stones[0] <= target) {
                return stones[0];
            }
            return 0;
        }
        if(dp[ind][target] != null) {
            return dp[ind][target];
        }
        int notTake = logic(ind-1, target, stones, dp);
        int take = 0;
        if(stones[ind] <= target) {
            take = stones[ind] +
                    logic(ind-1, target-stones[ind], stones, dp);
        }
        return dp[ind][target] = Math.max(take, notTake);
    }
}
