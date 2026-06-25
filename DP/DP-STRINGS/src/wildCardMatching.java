//https://leetcode.com/problems/wildcard-matching/description/

import java.util.Arrays;

public class wildCardMatching {
    public boolean isMatch(String s, String p) {
        int n = s.length();
        int m = p.length();
        int[][] dp = new int[n][m];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return helper(s, p, n - 1, m - 1, dp) == 1;
    }
    static int helper(String s, String p, int i, int j, int[][] dp) {
        // Both strings exhausted
        if (i < 0 && j < 0) return 1;
        // Pattern still remains, text exhausted
        if (i < 0 && j >= 0) {
            for (int k = 0; k <= j; k++) {
                if (p.charAt(k) != '*') return 0;
            }
            return 1;
        }
        // String remains, pattern exhausted
        if (j < 0 && i >= 0) return 0;
        if (dp[i][j] != -1) return dp[i][j];

        if (s.charAt(i) == p.charAt(j) || p.charAt(j) == '?') {
            return dp[i][j] = helper(s, p, i - 1, j - 1, dp);
        } else {
            if (p.charAt(j) == '*') {
                return dp[i][j] = (helper(s, p, i - 1, j, dp) == 1 || helper(s, p, i, j - 1, dp) == 1) ? 1 : 0;
            } else {
                return 0;
            }
        }
    }
    public boolean isMatchTabu(String s, String p){
        int n = s.length();
        int m = p.length();
        boolean [][] dp = new boolean[n+1][m+1];
        // base cases
        dp[0][0] = true;
        //non empty string but empty pattern
        for (int i = 1; i<=n; i++){
            dp[i][0] = false;
        }
        //not empty pattern but empty string
        for (int j = 1; j <= m ; j++) {
            if(p.charAt(j-1) == '*'){
                dp[0][j] = dp[0][j-1];
            } else{
                dp[0][j] = false;
            }
        }
        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=m ; j++) {
                if(s.charAt(i-1) == p.charAt(j-1) || p.charAt(j-1) == '?'){
                    dp[i][j] = dp[i-1][j-1];
                } else {
                    if(p.charAt(j-1) == '*'){
                        dp[i][j] = dp[i-1][j] || dp[i][j-1];
                    } else{
                        dp[i][j] = false;
                    }
                }
            }
        }
        return dp[n][m];
    }
}
