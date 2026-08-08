//https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iv/

import java.util.Arrays;

public class StocksIV {
    public int maxProfit(int k, int[] prices) {
        int n = prices.length;
        int[][][] dp = new int[n][2][k+1];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 2; j++) {
                Arrays.fill(dp[i][j], -1);
            }
        }
        return helper(prices, n, 0,0,k,dp);
    }
    private int helper(int[] prices, int n, int ind, int buy, int k, int[][][] dp){
        if(ind == n || k == 0) return 0;
        if(dp[ind][buy][k] != -1) return dp[ind][buy][k];
        int profit = 0;
        if (buy == 0) { // We can buy the stock
            profit = Math.max(0 + helper(prices, n, ind + 1, 0, k, dp),
                    -prices[ind] + helper(prices, n, ind + 1, 1, k, dp));
        }

        if (buy == 1) { // We can sell the stock
            profit = Math.max(0 + helper(prices, n, ind + 1, 1, k, dp),
                    prices[ind] + helper(prices, n, ind + 1, 0, k-1, dp));
        }
        return dp[ind][buy][k]= profit;
    }
    public int maxProfitTabU(int k, int[] prices){
        /*Meaning of one DP cell: dp[ind][buy][cap] means:
        Maximum profit you can earn starting from day ind, given that your current state is buy and you have cap transactions remaining. */
        int n = prices.length;
        int[][][] dp = new int[n+1][2][k+1];
        int profit = 0;
        for(int ind = n-1; ind>=0; ind--){
            for(int buy = 0; buy<=1; buy++){
                for(int cap = 1; cap<=k; cap++){
                    dp[ind][buy][0] =0;
                    dp[n][buy][cap]=0;
                    if(buy ==0){
                        profit = Math.max(0+dp[ind+1][0][cap],-prices[ind]+dp[ind+1][1][cap]);
                    } else {
                        profit = Math.max(0+dp[ind+1][1][cap],prices[ind]+dp[ind+1][0][cap-1]);
                    }
                    dp[ind][buy][cap] = profit;
                }
            }
        }
        return dp[0][0][k];
    }
    public int maxProfitSO(int k, int[] prices) {
        int n = prices.length;
        int[][] ahead = new int[2][k+1]; // dp for ind+1
        int[][] curr = new int[2][k+1];  // dp for ind

        for (int ind = n - 1; ind >= 0; ind--) {
            for (int buy = 0; buy <= 1; buy++) {
                for (int cap = 1; cap <= k; cap++) {
                    if (buy == 0) {
                        // Can buy
                        curr[buy][cap] = Math.max(
                                0 + ahead[0][cap],           // skip buying
                                -prices[ind] + ahead[1][cap] // buy now
                        );
                    } else {
                        // Can sell
                        curr[buy][cap] = Math.max(
                                0 + ahead[1][cap],               // skip selling
                                prices[ind] + ahead[0][cap - 1]  // sell now, reduce cap
                        );
                    }
                }
            }
            for (int i = 0; i < 2; i++) {
                for (int j = 1; j < k+1; j++) {
                    ahead[i][j] = curr[i][j];
                }
            }
        }
        return ahead[0][k];
    }
}
