//https://leetcode.com/problems/delete-operation-for-two-strings/

import java.util.Arrays;

public class minInsertDelete {
    public int minDistanceMemo(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();
        int[][] dp = new int[n][m];
        for(int[] row: dp){
            Arrays.fill(row, -1);
        }
        int lcs = helper(n-1,m-1,word1,word2, dp);
        int ans = (n-lcs) + (m-lcs);
        return ans;
    }
    static int helper(int ind1, int ind2, String word1, String word2, int[][] dp){
        if(ind1<0 || ind2<0) return 0;
        if(dp[ind1][ind2] != -1) return dp[ind1][ind2];
        if(word1.charAt(ind1) == word2.charAt(ind2)){
            return dp[ind1][ind2] = 1+helper(ind1-1, ind2-1, word1, word2, dp);
        } else {
            return dp[ind1][ind2] = Math.max(helper(ind1-1, ind2, word1, word2, dp), helper(ind1, ind2-1, word1, word2, dp));
        }
    }
    public int minDistance(String word1, String word2) {
        int n = word2.length();
        int m =word2.length();
        int[][] dp = new int[n+1][m+1]; // rightward shifted

        for(int i =0;i<=n; i++){
            dp[i][0] = 0;
        }
        for (int i = 0; i <=  m; i++) {
            dp[0][i] = 0;
        }

        //filling dp
        for (int ind1 = 1; ind1 <=n ; ind1++) {
            for (int ind2 = 1; ind2 <= m; ind2++) {
                if(word1.charAt(ind1 - 1) == word2.charAt(ind2 - 1)){ // rightward shift
                    dp[ind1][ind2] = 1+dp[ind1-1][ind2-1];
                } else{
                    dp[ind1][ind2] = Math.max(dp[ind1-1][ind2], dp[ind1][ind2-1]);
                }
            }
        }
        int lengthOfLCS = dp[n][m];
        return (n-lengthOfLCS) + (m -lengthOfLCS);
    }
    public int minDistanceSO(String tex1, String text2){
        int n = tex1.length();
        int m = text2.length();
        int[] prev = new int[m+1];
        int[] curr = new int[m+1];

        for (int ind1 = 1; ind1<=n; ind1++){
            for(int ind2 = 1; ind2<=m;ind2++){
                if(tex1.charAt(ind1-1) == text2.charAt(ind2-1)){
                    curr[ind2] = 1+ prev[ind2-1];
                } else {
                    curr[ind2] = Math.max(prev[ind2], curr[ind2-1]);
                }
            }
            // cur to prev
            prev = curr.clone();
        }
        int len = prev[m];
        return (n-len)+(m-len);
    }

}
