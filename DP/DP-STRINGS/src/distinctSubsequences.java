//https://leetcode.com/problems/distinct-subsequences/description/

import java.util.Arrays;

public class distinctSubsequences {
    static final int prime = 1000000007;
    public int numDistinct(String s, String t) {
        int n = s.length();
        int m = t.length();
        int[][] dp = new int[n][m];
        for(int[] rows: dp){
            Arrays.fill(rows,-1);
        }
        return helper(s,t,n-1,m-1, dp);
    }
    static int helper(String s, String t, int ind1, int ind2, int[][]dp){
        if(ind2<0) return 1; // target fully matched with source
        if(ind1<0) return 0; // source is empty, target still remains

        if(dp[ind1][ind2]!= -1) return dp[ind1][ind2];

        if(s.charAt(ind1) == t.charAt(ind2)){
            //matching and take
            int matchTake = helper(s,t,ind1-1,ind2-1,dp);
            int matchnotTake = helper(s,t,ind1-1,ind2,dp);
            //add the two and take modulo prime
            return dp[ind1][ind2] = (matchTake+matchnotTake) % prime;
        } else {
            // not matching hence move
            return dp[ind1][ind2] = helper(s,t,ind1-1, ind2,dp);
        }
    }
    public int numDistinctTabu(String s, String t){
        int prime = 1000000007;
        int n = s.length();
        int m = t.length();
        int [][] dp= new int[n+1][m+1];
        for (int i = 0; i <= n; i++) {
            dp[i][0] = 1;
        }
        // start from i coz 0th index is already filled from above loop
        for (int i = 1; i <= m; i++) {
            dp[0][i] = 0;
        }
        for (int ind1 = 1; ind1 <= n; ind1++) {
            for (int ind2 = 1; ind2 <= m; ind2++) {
                if(s.charAt(ind1-1) == t.charAt(ind2-1)){
                    dp[ind1][ind2] = (dp[ind1-1][ind2-1] + dp[ind1-1][ind2])%prime;
                } else{
                    dp[ind1][ind2] = dp[ind1-1][ind2]; // because ind1 represents source and hum source se target bana rahe hai, hence we move source....
                }
            }
        }
        return dp[n][m];
    }
    public int numDistinctSO(String s, String t){
        int prime = 1000000007;
        int n = s.length();
        int m = t.length();
        int[]prev = new int[m+1];
        int[] curr = new int[m+1];
        prev[0] = 1;
        curr[0] = 1;
        for (int ind1 = 1; ind1 <=n ; ind1++) {
            for (int ind2 = 1; ind2 <= m; ind2++) {
                if(s.charAt(ind1) == t.charAt(ind2)){
                    curr[ind2] = (prev[ind2-1] + prev[ind2]) % prime;
                } else{
                    curr[ind2] = prev[ind2];
                }
            }
            prev = curr.clone();
        }
        return prev[m];
    }

}
