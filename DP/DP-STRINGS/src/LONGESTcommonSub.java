//https://leetcode.com/problems/longest-common-subsequence/description/
import java.util.*;

public class LONGESTcommonSub {
    public int longestCommonSubsequence(String text1, String text2){
        int n =text1.length();
        int m = text2.length();
        int[][] dp = new int[n][m];
        for (int[] row: dp){
            Arrays.fill(row, -1);
        }
        return helper(n-1, m-1, text1, text2, dp);
    }
    static int helper(int ind1, int ind2, String text1, String text2, int[][]dp){
        if(ind1<0 || ind2<0) return 0;// base case

        //if result is already calc
        if(dp[ind1][ind2]!= -1){
            return dp[ind1][ind2];
        }
        if(text1.charAt(ind1) == text2.charAt(ind2)){ // match condition
            return dp[ind1][ind2] = 1 + helper(ind1-1, ind2-1, text1, text2, dp);
        } else{ //not match conditon
            return dp[ind1][ind2] = Math.max(helper(ind1-1,ind2,text1,text2,dp), helper(ind1, ind2-1,text1,text2,dp));
        }
    }

    public int longestCommonSubsequenceTabu(String text1, String text2){
        int n = text1.length();
        int m =text2.length();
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
                if(text1.charAt(ind1 - 1) == text2.charAt(ind2 - 1)){ // rightward shift
                    dp[ind1][ind2] = 1+dp[ind1-1][ind2-1];
                } else{
                    dp[ind1][ind2] = Math.max(dp[ind1-1][ind2], dp[ind1][ind2-1]);
                }
            }
        }
        return dp[n][m];
    }
    public int longestCommonSubsequenceSO(String tex1, String text2){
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
        return prev[m];
    }

}
