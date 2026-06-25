// https://leetcode.com/problems/minimum-cost-to-cut-a-stick/description/

import java.util.Arrays;

public class minCostToCut {
    public int minCost(int n, int[] cuts){
        int c = cuts.length;
        int[] newCuts = new int[c+2]; // coz you will add O on left and n on right
        newCuts[0] = 0;
        newCuts[c+1] = n;

        for (int i = 0; i < c; i++) {
            newCuts[i+1] = cuts[i];
        }
        Arrays.sort(newCuts);

        int[][] dp = new int[c+2][c+2];
        for(int[] row: dp){
            Arrays.fill(row, -1);
        }
        return helper(1,c, newCuts,dp);
    }
    private int helper(int i, int j, int[] cuts, int[][] dp){
        if(i>j) return 0;
        if(dp[i][j]!= -1) return dp[i][j];

        int min = Integer.MAX_VALUE;
        for (int ind = i; ind<=j; ind++){
            int cost = cuts[j+1] - cuts[i-1] + helper(i,ind-1,cuts,dp) + helper(ind+1,j,cuts,dp);
            min = Math.min(min,cost);
        }
        return dp[i][j] = min;
    }
    public int minCostTabu(int n, int[] cuts){
        int c = cuts.length;
        int[] newCuts = new int[c+2];
        newCuts[0] = 0;
        newCuts[c+1] = n;

        for (int i = 0; i < c; i++) {
            newCuts[i+1] = cuts[i];
        }
        Arrays.sort(newCuts);
        int[][] dp = new int[c+2][c+2];

        for(int i = c; i>=1; i--){ //tabulation is opposite
            for (int j = 1; j <=c ; j++) {
                if(i>j) continue; // base case
                int min = Integer.MAX_VALUE;
                for(int ind = i; ind<=j; ind++){
                    int ans = newCuts[j+1]- newCuts[i-1] + dp[i][ind-1] + dp[ind+1][j];
                    min = Math.min(min, ans);
                }
                dp[i][j] = min;
            }
        }
        return dp[1][c]; // stores the original cuts
    }
}
