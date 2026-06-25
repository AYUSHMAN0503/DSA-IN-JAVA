//https://leetcode.com/problems/shortest-common-supersequence/description/import java.io.*;
import java.io.*;
import java.util.*;

public class shortestCommSuperseq {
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