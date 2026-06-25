//https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-transaction-fee/

import java.util.Arrays;

public class transactionFeeStock {
    public int maxProfit(int[] prices, int fee) {
        int n = prices.length;
        int[][] dp = new int[n][2];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return getMaxProfit(prices, 0, 0, n, fee,dp);
    }

    private int getMaxProfit(int[] prices, int ind, int buy, int n ,int fee,int[][] dp){
        if(ind == n) return 0; //base case
        if(dp[ind][buy] != -1) return dp[ind][buy];
        int profit = 0;
        if(buy == 0) { // can buy
            profit = Math.max(0 + getMaxProfit(prices, ind+1, 0,n,fee,dp )/* skipped*/, -prices[ind] + getMaxProfit(prices, ind+1, 1 ,n,fee,dp)); //bought
        }
        if(buy == 1) { // can sell
            profit = Math.max(0+getMaxProfit(prices,ind+1,1,n,fee,dp)/* skipped*/, prices[ind] - fee + getMaxProfit(prices, ind+1,0,n,fee,dp));
        }
        dp[ind][buy] = profit;
        return profit;
    }
    public int maxProfitTabu(int[] prices, int fee){
        int n = prices.length;
        int[][] dp = new int[n+1][2];
        dp[n][0] = dp[n][1] = 0;
        int profit = 0;
        for(int ind = n-1; ind>=0; ind--){
            for(int buy = 0; buy<=1; buy++){
                if(buy == 0){ // dontn have stock can buy
                    profit = Math.max(0+dp[ind+1][0], -prices[ind] + dp[ind+1][1]);
                }
                if(buy == 1){ // have stock can sell
                    profit = Math.max(0+dp[ind+1][1], (prices[ind] - fee)+dp[ind+1][0]);
                }
                dp[ind][buy]= profit;
            }
        }
        return dp[0][0]; // stored at dp[0][0];
    }
    public int newProfitSO(int[] prices, int fee){
        int n = prices.length;
        int[] ahead = new int[2];
        int[] curr = new int[2];
        ahead[0] = ahead[1] =0; // no stocks to buy or sell
        int profit = 0;
        for(int ind = n-1; ind>=0; ind--){
            for(int buy = 0; buy<=1; buy++){
                if(buy == 0){
                    profit = Math.max(0+ ahead[0], -prices[ind]+ahead[1]);
                }
                if(buy == 1){
                    profit = Math.max(ahead[1], (prices[ind]-fee)+ahead[0]);
                }
                curr[buy]= profit;
            }
            // move the curr to ahead for next iterration
            ahead[0] = curr[0];
            ahead[1] = curr[1];
        }
        return curr[0];
    }
}
