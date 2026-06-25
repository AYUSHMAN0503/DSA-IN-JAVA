import java.util.*;
public class longestCommonSubsequencePrint {
    public String printLCS(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        int[][] dp = new int[n][m];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        // Step 1: Fill DP table using memoization
        helper(n - 1, m - 1, s1, s2, dp);
        // Step 2: Reconstruct LCS string
        StringBuilder lcs = new StringBuilder();
        int i = n - 1;
        int j = m - 1;
        while (i >= 0 && j >= 0) {
            if (s1.charAt(i) == s2.charAt(j)) {
                lcs.append(s1.charAt(i));
                i--;
                j--;
            }
            else {
                int up = 0;
                int left = 0;
                if (i > 0) {
                    up = dp[i - 1][j];
                }
                if (j > 0) {
                    left = dp[i][j - 1];
                }
                if (up >= left) {
                    i--;
                } else {
                    j--;
                }
            }
        }
        return lcs.reverse().toString();
    }

    static int helper(int i, int j, String s1, String s2, int[][] dp) {
        if (i < 0 || j < 0) {
            return 0;
        }
        if (dp[i][j] != -1) {
            return dp[i][j];
        }
        if (s1.charAt(i) == s2.charAt(j)) {
            dp[i][j] = 1 + helper(i - 1, j - 1, s1, s2, dp);
            return dp[i][j];
        } else{ //not match conditon
            return dp[i][j] = Math.max(helper(i-1,j,s1,s2,dp), helper(i, j-1,s1,s2,dp));
        }
    }
    public static void lcsPrint(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        // Step 1: Create DP table
        int[][] dp = new int[n + 1][m + 1];
        // Step 2: Fill DP table (tabulation)
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        // Step 3: Reconstruct LCS string
        StringBuilder lcs = new StringBuilder();
        int i = n;
        int j = m;
        while (i > 0 && j > 0) {
            if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                lcs.append(s1.charAt(i - 1));
                i--;
                j--;
            } else {
                if (dp[i - 1][j] > dp[i][j - 1]) {
                    i--;
                } else {
                    j--;
                }
            }
        }
        lcs.reverse();
    }

    public static void main(String[] args) {
        String  s1= "abcde";
        String s2= "bdgek";
        System.out.print("The Longest Common Subsequence is ");
        lcsPrint(s1,s2);
    }
}
