//https://leetcode.com/problems/coin-change/
import java.util.*;

public class coinChange {
    public int coinChange(int[] coins, int amount){
        int n = coins.length;
        int[][] dp = new int[n][amount+1];
        for(int[] row: dp){
            Arrays.fill(row, -1);
        }
        int ans = helper(coins, n-1, amount, dp);
        if(ans>= (int)Math.pow(10,9)){
            return -1;
        } else return ans;
    }
    static int helper(int[] coins, int ind, int amount ,int[][] dp){
        if(ind == 0){
            if(amount % coins[0] == 0){
                return amount/coins[0];
            } else return (int) Math.pow(10,9);
        }
        if(dp[ind][amount] != -1) return dp[ind][amount];

        int notTake = helper(coins, ind-1, amount, dp);
        int take = (int)1e9;
        if(coins[ind]<= amount){
            take = 1+helper(coins, ind, amount-coins[ind],dp);
        }
        return dp[ind][amount] = Math.min(take, notTake);

    }
    public int coinChangeTabu(int[] coins, int amount){
        /*dp[ind][amt] = Minimum number of coins required to make amount = amt using coins from index 0 to ind.*/
        int n = coins.length;
        int[][] dp = new int[n][amount+1];
        for(int amt = 0; amt<=amount; amt++){
            if(amt % coins[0] == 0){
                dp[0][amt] = amt/coins[0];
            } else {
                dp[0][amt] = (int) 1e9;
            }
        }
        for(int ind = 1; ind<n; ind++){
            for(int amt = 0; amt<=amount; amt++){
                int notTake =dp[ind-1][amt];
                int take = (int)1e9;
                if(coins[ind]<= amt){
                    take = 1 + dp[ind][amt-coins[ind]];
                }
                dp[ind][amt] = Math.min(take, notTake);
            }
        }
        int ans = dp[n-1][amount];
        if(ans>= (int)1e9){
            return -1;
        }  else {
            return ans;
        }
    }

}
