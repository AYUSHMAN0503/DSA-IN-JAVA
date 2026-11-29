//https://www.geeksforgeeks.org/problems/longest-common-substring1452/1
/*LCS asks for the answer for the entire prefixes, so helper(n-1,m-1) is enough.
Longest Common Substring asks for the best matching consecutive sequence ending at any pair of positions, so you need to consider every (i,j) endpoint.*/


import java.util.Arrays;

public class longestCommonSubstring {
    public int longestCommonSubstr(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        int[][] dp = new int[n][m];
        for(int[] row : dp) {
            Arrays.fill(row, -1);
        }
        int maxi = 0;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                maxi = Math.max(maxi, logic(i, j, s1, s2, dp));
            }
        }
        return maxi;
    }

    static int logic(int i, int j, String s1, String s2, int[][] dp) {
        if(i < 0 || j < 0) {
            return 0;
        }
        if(dp[i][j] != -1) {
            return dp[i][j];
        }
        if(s1.charAt(i) == s2.charAt(j)) {
            return dp[i][j] = 1 + logic(i-1, j-1, s1, s2, dp);
        }
        return dp[i][j] = 0;
    }
    public int longestCommonSubstrTabu(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        int [][] dp = new int[n+1][m+1];

        for (int i = 0; i < n; i++) {
            dp[i][0] = 0;
        }
        for (int i = 0; i < m; i++) {
            dp[0][i] = 0;
        }
        int ans = 0;
        for(int ind1 = 1; ind1<=n; ind1++){
            for (int ind2 = 1; ind2 <=m ; ind2++) {
                if(s1.charAt(ind1-1) == s2.charAt(ind2-1)){
                    dp[ind1][ind2] = 1+ dp[ind1-1][ind2-1];
                    ans = Math.max(ans, dp[ind1][ind2]);
                } else dp[ind1][ind2] = 0;
            }
        }
        return ans;
    }

    public int longestCommonSubstrSpaceOptimization(String s1, String s2){
        int n = s1.length();
        int m = s2.length();
        int[] prev = new int[m+1];
        int[] curr = new int[m+1];
        int ans = 0;
        for(int ind1 = 1; ind1<=n; ind1++) {
            for (int ind2 = 1; ind2 <= m; ind2++) {
                if(s1.charAt(ind1-1) == s2.charAt(ind2-1)){
                    curr[ind2] = 1+prev[ind2-1];
                    ans = Math.max(ans, curr[ind2]);
                } else curr[ind2] = 0;
            }
            prev = curr.clone();
        }
        return ans;
    }

}
