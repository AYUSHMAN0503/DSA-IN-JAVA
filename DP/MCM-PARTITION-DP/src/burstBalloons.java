//https://leetcode.com/problems/burst-balloons/
import java.io.*;
import java.io.InputStreamReader;
import java.util.*;

public class burstBalloons {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] newNums = new int[n+2];
        newNums[0] = 1;
        newNums[n+1] = 1;
        for (int i = 0; i < n; i++) {
            newNums[i+1] = nums[i];
        }
        int[][] dp = new int[n+2][n+2];
        for(int[] rows: dp){
            Arrays.fill(rows, -1);
        }
        return helper(1,n, newNums, dp);
    }
    private int helper(int i, int j, int[] nums, int[][] dp){
        if(i>j) return 0;
        if(dp[i][j] != -1) return dp[i][j];
        int max = Integer.MIN_VALUE;

        for(int ind = i; ind<=j; ind++){
            int cost = nums[i-1]*nums[ind]*nums[j+1] + helper(i, ind-1, nums,dp)+helper(ind+1, j, nums,dp);
            max = Math.max(max, cost);
        }
        return dp[i][j] = max;

    }
    public int maxCoinsTabu(int[] nums){
        int n = nums.length;
        int[] newNums = new int[n+2];
        newNums[0] = 1;
        newNums[n+1] = 1;
        for (int i = 0; i < n; i++) {
            newNums[i+1] = nums[i];
        }
        int[][] dp = new int[n+2][n+2];

        for(int i = n; i>=1; i--){
            for (int j = 1; j <=n ; j++) {
                if(i>j) continue;
                int maxi = Integer.MIN_VALUE;
                //now iterate over array
                for(int ind = i; ind<=j; ind++){
                    int cost = newNums[i-1]*newNums[ind]*newNums[j+1] + dp[i][ind-1] + dp[ind+1][j];
                    maxi = Math.max(maxi, cost);
                }
                dp[i][j] = maxi;
            }
        }
        return dp[1][n];
    }
}
class Samsung{
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int T = Integer.parseInt(st.nextToken());
        for(int t = 0; t<T; t++){
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int[] arr = new int[n];
            st = new StringTokenizer(br.readLine());
            for(int i =0; i<n; i++){
                arr[i] = Integer.parseInt(st.nextToken());
            }
            int[] newArr = new int[n+2];
            newArr[0] = 1;
            newArr[n+1] = 1;
            for(int i =0; i<n; i++){
                newArr[i+1] = arr[i];
            }
            int[][] dp = new int[n+2][n+2];
            for(int[] row: dp){
                Arrays.fill(row, -1);
            }
            int ans = helperr(1, n, newArr, dp);
            System.out.println(ans);
        }
    }
    static int helperr(int i, int j, int[] arr, int[][] dp){
        if(i>j) return 0;
        if(dp[i][j] != -1) return dp[i][j];
        int max = Integer.MIN_VALUE;
        for(int ind = i; ind<=j; ind++){
            int a = helperr(i, ind-1, arr, dp) + helperr(ind+1, j, arr, dp) + arr[i-1]*arr[ind]*arr[j+1];
            max= Math.max(a, max);
        }
        return dp[i][j] = max;
    }
}