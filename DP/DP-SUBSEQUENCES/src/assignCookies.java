//https://leetcode.com/problems/assign-cookies/
import java.util.*;
// ye leetcode mai nahi chalega

public class assignCookies {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int n = g.length;
        int m = s.length;
        int[][] dp = new int[n][m];
        for(int[] row: dp) {
            Arrays.fill(row, -1);
        }
        return helper(n, m, g,s, dp);
    }
    static int helper(int i, int j, int[] g, int[]s ,int[][]dp){
        if(i == 0 || j == 0) return 0;
        if(dp[i][j] != -1) return dp[i][j];
        //skip cookie
        int notTake = helper(i, j-1, g, s, dp);
        int take = 0;
        if(s[j-1] >= g[i-1]){
            take = 1 + helper(i-1, j-1, g, s, dp);
        }
        return dp[i][j] = Math.max(take, notTake);
    }

}
