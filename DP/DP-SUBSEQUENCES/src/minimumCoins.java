//https://leetcode.com/problems/coin-change/

import java.util.Arrays;

public class minimumCoins {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n][amount+1];
        for(int[] row: dp){
            Arrays.fill(row, -1);
        }
        int ans = helper(coins, n-1, amount, dp);
        if(ans >= (int)Math.pow(10,9)) {
            return -1;
        } return ans;
    }
    static int helper(int[] coins, int index, int amount, int[][] dp){
        if(index == 0) {
            if (amount % coins[0] == 0) {
                return amount / coins[0];
            } else return(int)Math.pow(10,9);
        }
        // results already calculated
        if(dp[index][amount] != -1){
            return dp[index][amount];
        }
        // min no of elements
        int noTake = 0 + helper(coins, index-1, amount, dp);
        int take = Integer.MAX_VALUE;
        if(coins[index]<=amount){
            take = 1 + helper(coins, index, amount - coins[index], dp);

        }
        return dp[index][amount] = Math.min(noTake,take);

    }
    public int coinChangeTabu(int[] coins, int amount){
        int n = coins.length;
        int [][] dp = new int[n][amount+1];
        for(int i =0; i<=amount; i++){
            if(i % coins[0] == 0){
                dp[0][i] = i/coins[0];
            } else {
                dp[0][i] = (int)1e9;
            }
        }

        // filling up the table bootom up
        for (int i = 1; i < n; i++) {
            for(int amt = 0; amt<=amount; amt++){
                int notTake = dp[i-1][amt];
                int take = (int)1e9;
                if(coins[i]<=amt)
                    take = 1+ dp[i][amt - coins[i]];
                //store
                dp[i][amt] = Math.min(notTake, take);
            }
        }
        int ans = dp[n-1][amount];
        if(ans>=(int)Math.pow(10,9)){
            return -1;
        }else return ans;
    }
    public int coinChangeSpaceOptimized(int[] coins, int amount){
        int n = coins.length;
        int[] prev = new int[amount+1];
        int[] curr = new int[amount+1];

        //initializing the prev array for the first element of the array..
        for (int i = 0; i <= amount; i++) {
            if(i%coins[0] == 0){
                prev[i] = i/coins[0];
            } else prev[i] = (int)Math.pow(10,9);
        }
        for (int ind = 1; ind < n; ind++) {
            for(int amt =0; amt<=amount; amt++){
                int notTake = 0 + prev[amt];
                int take = (int)1e9;

                if(coins[ind]<=amt){
                    take = 1+ curr[amt - coins[ind]];
                }
                curr[amt] = Math.min(notTake,take); // store the minimum amount in curr array
            }
            prev = curr.clone();
        }
        int ans = prev[amount];

        if(ans>=(int)Math.pow(10,9)){
            return -1;
        } else return ans;
    }
}
