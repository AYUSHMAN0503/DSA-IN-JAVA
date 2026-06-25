//https://leetcode.com/problems/edit-distance/description/

import java.util.Arrays;

public class edit {
    public int minDistance(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();
        int[][] dp = new int[n][m];
        for(int[] row: dp){
            Arrays.fill(row,-1);
        }
        return helper(n-1,m-1, word1, word2, dp);
    }
    static int helper(int i, int j, String word1, String word2, int[][] dp){
        //base cases
        //If either i or j becomes -1, return the number of remaining characters in the other string (i.e., insert all or delete all).
        if(i<0) return j+1;
        if(j<0) return i +1;

        if(dp[i][j] != -1) return dp[i][j];

        if(word1.charAt(i) == word2.charAt(j)){
           return dp[i][j] = helper(i-1,j-1, word1, word2, dp);
        } else{
            //Among the three operations, return the minimum value.
            return dp[i][j] = 1 + Math.min(helper(i,j-1,word1,word2,dp), Math.min(helper(i-1,j,word1,word2,dp), helper(i-1,j-1,word1, word2,dp)));
        }
        // i, j-1 is hypothetical insert
        // i-1, j is hypothetical delete
        // i-1, j-1 is hypothetical replace
    }
    public int minDistanceTabu(String word1,String word2){
        int n = word1.length();
        int m = word2.length();
        int[][] dp = new int[n+1][m+1];
        for(int i = 0; i<=n; i++){
            dp[i][0] = i;
        }
        for(int j = 0; j<=m; j++){
            dp[0][j] = j;
        }
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    dp[i][j] = 1 + Math.min(dp[i - 1][j - 1], Math.min(dp[i - 1][j], dp[i][j - 1]));
                }
            }
        }
        return dp[n][m];

    }
    public int minDistanceSO(String word1, String word2){
        int n = word1.length();
        int m = word2.length();

        int[] prev = new int[m + 1];
        int[] curr = new int[m + 1];
        for (int j = 0; j <= m; j++) {
            prev[j] = j;
        }
        for (int i = 1; i <=n ; i++) {
            curr[0] =  i;
            for (int j = 1; j <=m ; j++) {
                if(word1.charAt(i-1) == word2.charAt(j-1)){
                    curr[j] = prev[j-1];
                } else{
                    curr[j] = 1 + Math.min(prev[j], Math.min(curr[j-1], prev[j-1]));
                }
            }
            prev = curr.clone();
        }
        return prev[m];
    }

}
