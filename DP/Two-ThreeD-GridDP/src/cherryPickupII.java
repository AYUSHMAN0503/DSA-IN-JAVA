import java.util.*;
//https://leetcode.com/problems/cherry-pickup-ii/description/

public class cherryPickupII {
    public int cherryPickup(int[][] grid){
        int n = grid.length;
        int m = grid[0].length;
        int[][][] dp = new int[n][m][m];
        for(int i =0; i<n; i++){
            for(int j =0;j<m; j++){
                Arrays.fill(dp[i][j], -1);
            }
        }
        // we are starting from top because the starting is fixed and ending aint fixed hence we start from 0. i is loop, j1 is robo1, j2 is robo 2.
        return logic(0,0, m-1,n,m,grid, dp);
    }
    static int logic(int i, int j1, int j2, int n, int m, int[][] grid, int[][][] dp){
        //invalid column
        if(j1<0|| j1>=m || j2<0 || j2>=m){
            return Integer.MIN_VALUE;
        }
        if(i == n-1){
            if(j1 == j2){
                return grid[i][j1];
            }
            return grid[i][j1] + grid[i][j2];
        }
        if(dp[i][j1][j2] != -1){
            return dp[i][j1][j2];
        }
        int maxi = Integer.MIN_VALUE;
        //dj1 is robo 1 , dj2 is exploring paths for robo2, total 9 explorations
        for(int dj1 = -1; dj1<= 1; dj1++){
            for(int dj2 = -1; dj2 <=1; dj2++) {
                int ans = 0;
                if(j1==j2){
                    ans = grid[i][j1];
                }else{
                    ans = grid[i][j1]+grid[i][j2];
                }
                ans+= logic(i + 1, j1 + dj1, j2 + dj2, n, m, grid, dp);
                maxi = Math.max(maxi, ans);
            }
        }
        return dp[i][j1][j2] = maxi;
    }
}
