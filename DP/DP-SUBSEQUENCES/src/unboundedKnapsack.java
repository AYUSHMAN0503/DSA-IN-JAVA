//https://www.geeksforgeeks.org/problems/knapsack-with-duplicate-items4201/1

import java.util.Arrays;

public class unboundedKnapsack {
    static int knapSack(int[] val, int[] wt, int capacity) {
        int n = val.length;
        int[][] dp = new int[n][capacity+1];
        for(int[] row: dp){
            Arrays.fill(row,-1);
        }
        return knapsackReccuranceLogic(val, wt, n-1, capacity, dp);
    }
    static int knapsackReccuranceLogic(int[] val, int[] wt, int ind, int capacity, int[][]dp){
        if(ind == 0){
            return((int) (capacity/wt[0])) * val[0];
        }
        if(dp[ind][capacity] != -1){
            return dp[ind][capacity];
        }
        int notTaken = 0 + knapsackReccuranceLogic(val, wt, ind-1,capacity,dp);
        int taken = Integer.MIN_VALUE;
        if(wt[ind]<=capacity){
            taken = val[ind] + knapsackReccuranceLogic(val,wt, ind,capacity - wt[ind],dp);

        }
        return dp[ind][capacity] = Math.max(notTaken, taken);
    }
    public int knapSackTabu(int val[], int wt[], int capacity) {
        int n = val.length;
        int[][] dp = new int[n][capacity + 1];
        for (int cap = 0; cap <= capacity; cap++) {
            dp[0][cap] = (cap / wt[0]) * val[0];
        }
        for (int ind = 1; ind < n; ind++) {
            for (int cap = 0; cap <= capacity; cap++) {
                int notTaken = dp[ind - 1][cap];
                int taken = Integer.MIN_VALUE;
                if (wt[ind] <= cap) {
                    taken = val[ind] + dp[ind][cap - wt[ind]];
                }
                dp[ind][cap] = Math.max(notTaken, taken);
            }
        }
        return dp[n - 1][capacity];
    }

    public int knapSackSpaceOptimized(int[] val, int[] wt, int capacity){
        int n = val.length;
        int[] prev = new int[capacity+1];
        int[] curr = new int[capacity +1];
        for (int i = 0; i <= capacity; i++) {
            if(i%wt[0] == 0){
                prev[i] = (i/wt[0])*val[0];
            } else prev[i]=0;
        }
        for (int ind = 1; ind <n ; ind++) {
            for(int cap =0; cap<= capacity; cap++){
                int notTake = prev[cap];
                int take = Integer.MIN_VALUE;
                if(wt[ind]<=cap){
                    take = val[ind] + curr[cap-wt[ind]];
                }
                curr[cap] = Math.max(notTake, take);
            }
            prev = curr.clone();
        }
        return curr[capacity];
    }
}
//val = {10, 40, 50};
//wt  = {1,  3,  4};
//capacity = 6;
