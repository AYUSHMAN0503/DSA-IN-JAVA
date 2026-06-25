// o(n) time
//O(n) space since no recurssion stack is used


public class DPtabu {
    public static int fib(int n){
        if(n<=1) return n;

        int[] dp = new int[n+1];
        dp[0] = 0;
        dp[1] = 1;
        // fill the table
        for (int i = 2; i <=n ; i++) {
            dp[i] = dp[i-1]+dp[i-2];

        }
        return dp[n];
    }
    public static int tabu(int n){
        if(n<=1) return n;
        int[] dp = new int[n+1];
        dp[0] = 0;
        dp[1] = 1;

        for(int i = 2; i<=n; i++){
            dp[i] = dp[i-1]+dp[i-2];
        }
        return dp[n];
    }

}
