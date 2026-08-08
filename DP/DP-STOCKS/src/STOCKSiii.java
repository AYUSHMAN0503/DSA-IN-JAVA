//https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/

import java.util.Arrays;

public class STOCKSiii {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][][] dp = new int[n][2][3];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 2; j++) {
                Arrays.fill(dp[i][j], -1);
            }
        }
        return helper(prices, n, 0,0,2,dp);
    }
    private int helper(int[] prices, int n, int ind, int buy, int cap, int[][][] dp){
        if(ind == n || cap == 0) return 0;
        if(dp[ind][buy][cap] != -1) return dp[ind][buy][cap];
        int profit = 0;
        if (buy == 0) { // We can buy the stock
            profit = Math.max(0 + helper(prices, n, ind + 1, 0, cap, dp),
                    -prices[ind] + helper(prices, n, ind + 1, 1, cap, dp));
        }

        if (buy == 1) { // We can sell the stock
            profit = Math.max(0 + helper(prices, n, ind + 1, 1, cap, dp),
                    prices[ind] + helper(prices, n, ind + 1, 0, cap - 1, dp));
        }
        return dp[ind][buy][cap]= profit;
    }

    public int maxProfitTabU(int[] prices){
        int n = prices.length;
        int[][][] dp = new int[n+1][2][3];
        int profit = 0;
        //base case 1: ind ==n
        for(int buy = 0; buy<=1; buy++){
            for(int cap = 0; cap<=2; cap++){
                dp[n][buy][cap] = 0;
            }
        }
        //base case 2 = cap == 0;
        for(int ind = 0; ind<=n; ind++){
            for(int buy = 0; buy<=1; buy++){
                dp[ind][buy][0] = 0;
            }
        }

        //fill the table
        for(int ind = n-1; ind>=0; ind--){
            for(int buy = 0; buy<=1; buy++){
                for(int cap = 1; cap<=2; cap++){
                    if(buy == 0){
                        profit = Math.max(dp[ind+1][0][cap], -prices[ind] + dp[ind+1][1][cap]);
                    } else {
                        profit = Math.max(dp[ind+1][1][cap], prices[ind] + dp[ind+1][0][cap-1]);
                    }
                    dp[ind][buy][cap] = profit;
                }
            }
        }
        return dp[0][0][2];
    }
    public int maxProfitSO(int[] prices) {
        int n = prices.length;
        int[][] ahead = new int[2][3]; // dp for ind+1
        int[][] curr = new int[2][3];  // dp for ind

        for (int ind = n - 1; ind >= 0; ind--) {
            for (int buy = 0; buy <= 1; buy++) {
                for (int cap = 1; cap <= 2; cap++) {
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
            // Shift window
            for (int i = 0; i < 2; i++) {
                for (int j = 1; j < 3; j++) {
                    ahead[i][j] = curr[i][j];
                }
            }
        }
        return ahead[0][2]; // at start: can buy, full cap
    }

}
