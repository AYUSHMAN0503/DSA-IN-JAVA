//https://leetcode.com/problems/best-time-to-buy-and-sell-stock/description/
public class STOCKSi {
    public int maxProfit(int[] prices) {
        int maximumProfit = 0;
        int min = prices[0];

        for (int i = 1; i <prices.length ; i++) {
            int currProfit = prices[i] - min; // profit on selling on that particular day
            maximumProfit = Math.max(maximumProfit, currProfit);
            min = Math.min(min, prices[i]);
        }
        return maximumProfit;
    }
}
