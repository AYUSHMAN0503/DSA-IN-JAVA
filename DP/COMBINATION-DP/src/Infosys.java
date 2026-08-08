import java.util.Arrays;

public class Infosys {
    public static int solve(int N, int W, int S, int[][] items){
        int len = N*S;
        int[][] dp = new int[N][W+1];
        for(int[] row: dp){
            Arrays.fill(row, -1);
        }
        return helper(N-1, W,S, dp, items);
    }
    static int helper(int ind, int W, int S, int [][] dp, int [][] items){
        if(W<0){
            return Integer.MIN_VALUE;
        }
        if(ind<0){
            return 0;
        }
        if(dp[ind][W] != -1) {
            return dp[ind][W];
        }
        int notTake = helper(ind-1, W, S,dp, items);
        int take = Integer.MIN_VALUE;
        for(int i = ind*S; i<(ind+1) *S; i++){
            if(items[i][0] == -1){
                continue;
            }
            int wt = items[i][0];
            int val = items[i][1];
            if(wt<=W){
                int prev = helper(ind-2, W-wt, S, dp, items);
                if(prev!= Integer.MIN_VALUE){
                    take = Math.max(take, val + prev);
                }
            }
        }
        return dp[ind][W] = Math.max(take, notTake);
    }
    /* notTake = Skip this entire group and move to ind - 1.
    take = Pick the best single item from this group, then continue from ind - 2 because the adjacent group must be skipped.*/
}
