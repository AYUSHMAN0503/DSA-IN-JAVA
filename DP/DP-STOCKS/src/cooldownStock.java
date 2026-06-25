//https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-cooldown/

import java.util.Arrays;

public class cooldownStock {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n][2];
        for(int[] row: dp){
            Arrays.fill(row, -1);
        }
        return helper(prices,0,0,n,dp);
    }
    private int helper(int[] prices, int ind, int buy, int n,int[][] dp){
        if(ind >= n) return 0 ;
        if(dp[ind][buy] != -1) return dp[ind][buy];
        int profit = 0;
        if(buy == 0){
            profit = Math.max(0+helper(prices, ind+1,0,n,dp),(-prices[ind] + helper(prices, ind+1,1, n, dp)) );
        }
        if(buy == 1){ // can sell
            profit = Math.max(0+helper(prices, ind+1,1,n,dp),(prices[ind] + helper(prices, ind+2,0, n, dp)) );
        }
        return dp[ind][buy] = profit;
    }
    public int maxProfitTabu(int[] prices){
        int n = prices.length;
        long[][] dp = new long[n+2][2];
        dp[n][0] = dp[n][1] = 0;
        long profit = 0;
        for(int ind = n-1; ind>=0; ind--){
            for(int buy = 0; buy<=1; buy++){
                if(buy == 0){ // dontn have stock can buy
                    profit = Math.max(0+dp[ind+1][0], -prices[ind] + dp[ind+1][1]);
                }
                if(buy == 1){ // have stock can sell
                    profit = Math.max(0+dp[ind+1][1], prices[ind]+dp[ind+2][0]);
                }
                dp[ind][buy]= profit;
            }
        }
        return Math.toIntExact(dp[0][0]); // stored at dp[0][0];
    }
    public int newProfitSO(int[] prices){
            int n = prices.length;
            // ahead1 = dp[ind+1], ahead2 = dp[ind+2]
            int[] ahead1 = new int[2];
            int[] ahead2 = new int[2];
            int[] curr   = new int[2];

            for (int ind = n - 1; ind >= 0; ind--) {
                for (int buy = 0; buy <= 1; buy++) {
                    if (buy == 0) {
                        // Can buy
                        curr[buy] = Math.max(
                                ahead1[0],                 // skip
                                -prices[ind] + ahead1[1]   // buy
                        );
                    } else {
                        // Can sell
                        curr[buy] = Math.max(
                                ahead1[1],                 // skip
                                prices[ind] + ahead2[0]    // sell + cooldown
                        );
                    }
                }
                // Shift states
                ahead2 = ahead1.clone();
                ahead1 = curr.clone();
            }

            return ahead1[0];
        }


}
