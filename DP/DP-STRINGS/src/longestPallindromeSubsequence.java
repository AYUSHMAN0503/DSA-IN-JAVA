//https://leetcode.com/problems/longest-palindromic-subsequence/description/

import java.util.Arrays;

public class longestPallindromeSubsequence {
    public int longestPalindromeSubseqMemo(String s) {
        String r = new StringBuilder(s).reverse().toString();
        int n = s.length();
        int m = r.length();
        int[][] dp = new int[n][m];
        for(int[] row: dp){
            Arrays.fill(row, -1);
        }
        return helper(n-1, m-1, s, r, dp);
    }
    static int helper(int ind1, int ind2, String s, String r, int[][] dp){
        if(ind1<0 || ind2<0) return 0;
        if(dp[ind1][ind2] != -1) return dp[ind1][ind2];
        if(s.charAt(ind1) == r.charAt(ind2)){
            return dp[ind1][ind2] = 1 + helper(ind1-1, ind2-1, s, r, dp);
        } else {
            return dp[ind1][ind2] = Math.max(helper(ind1-1, ind2, s, r, dp), helper(ind1, ind2-1, s,r, dp));
        }
    }
    public int longestPalindromeSubseqTabu(String s) {
        String s1 = s;
        String s2 = new StringBuilder(s1).reverse().toString();
        int n = s1.length();
        int m = s2.length();
        int[][] dp = new int[n+1][m+1];
        //LCS of any string with empty string is 0
        //👉 If second string is empty, LCS length is 0.
        for (int i = 0; i < n; i++) {
            dp[i][0] = 0;
        }
        //👉 If first string is empty, LCS length is 0.
        for (int i = 0; i < m; i++) {
            dp[0][i] = 0;
        }
        for(int ind1 =1 ; ind1<=n; ind1++){
            for (int ind2 = 1; ind2 <= m; ind2++) {
                if(s1.charAt(ind1-1) == s2.charAt(ind2-1)){
                    dp[ind1][ind2] =  1+ dp[ind1-1][ind2-1];
                } else dp[ind1][ind2] = Math.max(dp[ind1-1][ind2], dp[ind1][ind2-1]);
            }
        }
        return dp[n][m]; //insert kia hai
    }
    public int longestPalindromeSubseqSpaceOP(String s) {
        String s1 = s;
        String s2 = new StringBuilder(s1).reverse().toString();
        int n = s1.length();
        int m = s2.length();
        int[] prev = new int[m+1];
        int[] curr = new int[m+1];

        for(int ind1 =1 ; ind1<=n; ind1++){
            for (int ind2 = 1; ind2 <= m; ind2++) {
                if(s1.charAt(ind1-1) == s2.charAt(ind2-1)){
                    curr[ind2] =  1+ prev[ind2-1];
                } else curr[ind2] = Math.max(prev[ind2], curr[ind2-1]);
            }
            prev = curr.clone();
        }
        return prev[m];
    }
}
