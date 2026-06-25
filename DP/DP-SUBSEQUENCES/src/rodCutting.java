import java.util.Arrays;

public class rodCutting {
    public int cutRod(int[] price) {
        int n = price.length;
        int[][] dp = new int[n][n+1];
        for(int[] row: dp){
            Arrays.fill(row, -1);
        }
        return helper(n-1, n,price ,dp);
    }
    static int helper(int ind, int length, int[] price, int[][] dp){
        if(ind == 0){
            return length*price[0];
        }
        if(dp[ind][length] != -1){
            return dp[ind][length];
        }
        int notTake = helper(ind-1, length, price, dp);
        int take = Integer.MIN_VALUE;
        int rodLength = ind+1;
        if(rodLength<= length){
            take = price[ind] + helper(ind, length-rodLength, price, dp);
        }
        return dp[ind][length] = Math.max(take, notTake);
    }
}
