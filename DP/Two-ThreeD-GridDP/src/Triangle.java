//https://leetcode.com/problems/triangle/

import java.util.Arrays;
import java.util.List;

public class Triangle {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[][] dp = new int[n][n];

        // fill the bottom row as the base case
        //The bottom row is the base case because no moves are possible beyond it, so the minimum path sum from any bottom cell equals its own value.
        for (int j = 0; j < triangle.get(n-1).size(); j++) {
            dp[n -1][j] = triangle.get(n - 1).get(j);
        }
        //building dp from bottom to top
        for (int i = n-2; i>=0; i--){
            for (int j = 0; j <=i; j++) {
                int down = dp[i+1][j]+ triangle.get(i).get(j);
                int diagonal = dp[i+1][j+1] + triangle.get(i).get(j);
                dp[i][j] = Math.min(down,diagonal);
            }
        }
        // top cell
        return dp[0][0];
    }
    public int minimumTotalRecur(List<List<Integer>> triangle){
        int n = triangle.size();
        int[][] dp = new int[n][n];
        for (int[] rows:dp){
            Arrays.fill(rows, -1);
        }
        return min(0,0,triangle, dp); // because n-1, m-1 is not uniform, matlab vo fixed nahi hai, last row, mai koi bhi hoskta hai isliye 0,0 liya hai
    }
    static int min(int i, int j, List<List<Integer>> triangle, int[][]dp) {
        int n = triangle.size();
        if(i == n-1) return triangle.get(i).get(j);
        if(dp[i][j] != -1) return dp[i][j];

        int down = triangle.get(i).get(j) + min(i+1,j,triangle,dp);
        int diagonal = triangle.get(i).get(j) + min(i+1,j+1,triangle,dp);
        dp[i][j] = Math.min(down,diagonal);
        return dp[i][j];
    }
    public int minimumTotalSpaceOptimized(List<List<Integer>> triangle){
        int n = triangle.size();
        int[] front = new int[n];
        int[] curr = new int[n];

        for (int j = 0; j < n; j++) {
            front[j] = triangle.get(n-1).get(j);
        }
        for (int i = n-2; i >= 0; i++) {
            for (int j = i; j >=0 ; j++) {
                int down = triangle.get(i).get(j) + front[j];
                int diagonal = triangle.get(i).get(j) + front[j+1];
                //store the minimum in curr array
                curr[j] = Math.min(down,diagonal);
            }
            front = curr.clone();
        }
        return front[0];
    }

}
