public class StocksII {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        Integer[][] dp = new Integer[n][2];
        return getMaxProfit(prices, 0, 0, n, dp);
    }

    private int getMaxProfit(int[] prices, int ind, int buy, int n, Integer[][] dp) {
        if (ind == n) return 0;
        if (dp[ind][buy] != null) return dp[ind][buy];
        int profit;
        if (buy == 0) { // can buy
            profit = Math.max(
                    getMaxProfit(prices, ind + 1, 0, n, dp),              // skip
                    -prices[ind] + getMaxProfit(prices, ind + 1, 1, n, dp) // buy
            );
        } else { // can sell
            profit = Math.max(
                    getMaxProfit(prices, ind + 1, 1, n, dp),              // skip
                    prices[ind] + getMaxProfit(prices, ind + 1, 0, n, dp) // sell
            );
        }
        dp[ind][buy] = profit;
        return profit;
    }

    public int maxProfitTabu(int[] prices){
        /*What does one cell mean?
            Take
            dp[3][0]=3
            Meaning
        Starting from day 3, while not owning a stock, the maximum profit you can still make is 3.*/
        int n = prices.length;
        long[][] dp = new long[n+1][2];
        dp[n][0] = dp[n][1] = 0;
        long profit = 0;
        for(int ind = n-1; ind>=0; ind--){
            for(int buy = 0; buy<=1; buy++){
                if(buy == 0){ // dontn have stock can buy
                    profit = Math.max(0+dp[ind+1][0], -prices[ind] + dp[ind+1][1]);
                }
                if(buy == 1){ // have stock can sell
                    profit = Math.max(0+dp[ind+1][1], prices[ind]+dp[ind+1][0]);
                }
                dp[ind][buy]= profit;
            }
        }
        return Math.toIntExact(dp[0][0]); // stored at dp[0][0];
    }
    public int newProfitSO(int[] prices){
        int n = prices.length;
        long[] ahead = new long[2];
        long[] curr = new long[2];
        ahead[0] = ahead[1] =0; // no stocks to buy or sell
        long profit = 0;
        for(int ind = n-1; ind>=0; ind--){
            for(int buy = 0; buy<=1; buy++){
                if(buy == 0){
                    profit = Math.max(0+ ahead[0], -prices[ind]+ahead[1]);
                }
                if(buy == 1){
                    profit = Math.max(ahead[1], prices[ind]+ahead[0]);
                }
                curr[buy]= profit;
            }
            // move the curr to ahead for next iterration
            ahead[0] = curr[0];
            ahead[1] = curr[1];
        }
        return Math.toIntExact(curr[0]);
    }
}
