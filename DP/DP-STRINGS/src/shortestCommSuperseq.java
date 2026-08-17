//https://leetcode.com/problems/shortest-common-supersequence/description/import java.io.*;
import java.io.*;
import java.util.*;

public class shortestCommSuperseq {
    public String shortestCommonSuperSequenceMemo(String str1, String str2){
        int n = str1.length();
        int m = str2.length();
        int[][] dp = new int[n][m];
        for(int[] row: dp){
            Arrays.fill(row, -1);
        }
        helper(n-1, m-1, str1, str2, dp);
        int i = n-1;
        int j = m-1;
        StringBuilder ansRev = new StringBuilder();
        while(i>=0 && j>=0){
            if(str1.charAt(i) == str2.charAt(j)){
                ansRev.append(str1.charAt(i));
                i--;
                j--;
            } // take character from string 1
            else if ((i>0 ? helper(i-1, j, str1, str2,dp): 0)> (j>0 ? helper(i,j-1, str1, str2, dp): 0)){
                ansRev.append(str1.charAt(i));
                i--;
            } // take character from string 2
            else {
                ansRev.append(str2.charAt(j));
                j--;
            }
        }
        while (i >= 0) {
            ansRev.append(str1.charAt(i));
            i--;
        }
        while (j >= 0) {
            ansRev.append(str2.charAt(j));
            j--;
        }
        return ansRev.reverse().toString();
    }
    static int helper(int ind1, int ind2, String str1, String str2, int[][] dp){
        if(ind1<0 || ind2<0) return 0;
        if(dp[ind1][ind2] != -1){
            return dp[ind1][ind2];
        }
        if(str1.charAt(ind1) == str2.charAt(ind2)){
            return dp[ind1][ind2] = 1 + helper(ind1-1, ind2-1, str1, str2, dp);
        } else {
            return dp[ind1][ind2] = Math.max(helper(ind1-1, ind2, str1, str2, dp), helper(ind1, ind2-1, str1, str2, dp));
        }
    }

    public String shortestCommonSupersequence(String str1, String str2) {
        int n = str1.length();
        int m = str2.length();
        int[][] dp = new int[n+1][m+1];
        for (int i = 0; i < n; i++) {
            dp[i][0] = 0;
        }
        for (int i = 0; i < m; i++) {
            dp[0][i] = 0;
        }
        for (int ind1 = 1; ind1 <= n; ind1++) {
            for (int ind2 = 1; ind2 <= m; ind2++) {
                if(str1.charAt(ind1 - 1) == str2.charAt(ind2 - 1)){
                    dp[ind1][ind2] = 1 + dp[ind1 -1][ind2 -1];
                } else {
                    dp[ind1][ind2] = Math.max(dp[ind1-1][ind2], dp[ind1][ind2-1]);
                }
            }
        }
        int length =dp[n][m];
        int i = n, j= m;
        int index = length-1;
        String ansRev = "";
        while(i>0 && j>0){
            if(str1.charAt(i-1) == str2.charAt(j-1)){
                ansRev += str1.charAt(i-1);
                index--;
                i--;
                j--;
            } else if(dp[i-1][j]>dp[i][j-1]){
                ansRev += str1.charAt(i-1);
                i--;
            } else{
                ansRev += str2.charAt(j-1);
                j--;
            }
        }
        //add remaining chars
        while(i>0) {
            ansRev += str1.charAt(i - 1);
            i--;
        }
        while(j>0) {
            ansRev += str2.charAt(j - 1);
            j--;
        }
        String ans = new StringBuilder(ansRev).reverse().toString();
        return ans;
    }
}

class Samsung{
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        String s1 = st.nextToken();
        st = new StringTokenizer(br.readLine());
        String s2 = st.nextToken();
        int n = s1.length();
        int m = s2.length();
        int[][] dp = new int[n+1][m+1];
        for (int i = 0; i < n; i++) {
            dp[i][0] = 0;
        }
        for (int i = 0; i < m; i++) {
            dp[0][i] = 0;
        }
        for(int i = 1; i<=n; i++){
            for(int j = 1; j<=m; j++){
                if(s1.charAt(i-1) == s2.charAt(j-1)){
                    dp[i][j] =  1 + dp[i-1][j-1];
                } else {
                    dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
                }
            }
        }
        StringBuilder scs = new StringBuilder();
        int i = n;
        int j = m;
        while(i > 0 && j > 0) {
            if(s1.charAt(i - 1) == s2.charAt(j - 1)) {
                scs.append(s1.charAt(i - 1));
                i--;
                j--;
            } else if(dp[i - 1][j] > dp[i][j - 1]) {
                scs.append(s1.charAt(i - 1));
                i--;
            } else {
                scs.append(s2.charAt(j - 1));
                j--;
            }
        }
        // Add remaining characters
        while(i > 0) {
            scs.append(s1.charAt(i - 1));
            i--;
        }
        while(j > 0) {
            scs.append(s2.charAt(j - 1));
            j--;
        }
        System.out.println(scs.reverse().toString());
    }
}