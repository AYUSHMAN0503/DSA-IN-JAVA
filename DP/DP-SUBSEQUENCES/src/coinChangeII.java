//https://leetcode.com/problems/coin-change-ii/description/

import java.lang.reflect.Array;
import java.util.Arrays;

public class coinChangeII {
    public int change(int amount, int[] coins){
        int n = coins.length;
        int[][] dp = new int[n][amount+1];
        for(int[]row:dp){
            Arrays.fill(row,-1);
        }
        return helper(coins, n-1, amount, dp);
    }
    static int helper(int[] coins, int index, int amount, int[][] dp){
        if(index == 0){ // check if amount is formed only by this index
            return (amount % coins[0] == 0) ? 1 : 0;
        }
        if(dp[index][amount] != -1) return dp[index][amount];

        int notTake =  helper(coins, index-1, amount, dp);
        int take = 0;
        if(coins[index]<=amount){
            take = helper(coins, index, amount - coins[index],dp);
        }
        dp[index][amount] = notTake + take;
        return dp[index][amount];
    }
    public int changeTabu(int amount, int[] coins){
        int n = coins.length;
        int[][] dp = new int[n][ amount + 1];
        for (int i = 0; i<=amount; i++){
            if(i % coins[0] == 0){
                dp[0][i] = 1;
            } else dp[0][i] =0;
        }
        for (int i = 1; i < n; i++) { // coins
            for (int j = 0; j <= amount; j++) {
                int notTake = dp[i-1][j];
                int take = 0;
                if(coins[i]<=j) {
                    take = dp[i][j-coins[i]];
                }
                dp[i][j] = notTake + take;
            }
        }
        return dp[n-1][amount];
    }
    public int changeSpace(int amount, int[] coins) {
        int n = coins.length;
        int[][] dp = new int[n][amount + 1];

        // Base case: filling row 0 (using only coins[0])
        for (int t = 0; t <= amount; t++) {
            if (t % coins[0] == 0) dp[0][t] = 1;
            else dp[0][t] = 0;
        }

        // Fill the table
        for (int i = 1; i < n; i++) { // coins
            for (int t = 0; t <= amount; t++) { // targets
                int notTake = dp[i - 1][t];
                int take = 0;
                if (coins[i] <= t) {
                    take = dp[i][t - coins[i]];
                }
                dp[i][t] = notTake + take;
            }
        }

        return dp[n - 1][amount];
    }


}
