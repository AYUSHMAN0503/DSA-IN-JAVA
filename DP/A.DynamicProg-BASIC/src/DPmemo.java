import java.util.*;

// memo == top down
//Time Complexity: O(n)
//🔹 Space Complexity: O(n) + O(n) (for recursion stack)
public class DPmemo {
    public static int fib(int n, int[] dp){
        if(n<=1) return n;
        if(dp[n] != -1) return dp[n];
        // recursive call
        dp[n] = fib(n-1,dp) + fib(n-2, dp);
        return dp[n];
    }

    public static void main(String[] args) {
        int n = 3;
        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);
        System.out.println(fib(n, dp));
    }
}
