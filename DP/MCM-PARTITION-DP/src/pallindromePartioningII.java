import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class pallindromePartioningII {
    public int minCut(String s){
        int n = s.length();
        int[] dp = new int[n];
        Arrays.fill(dp, -1);
        return helper(0, s, dp)-1; //cuts = partitions − 1
    }
    private int helper(int start, String s, int[] dp){
        int n = s.length();
        if(start == n) return 0;
        if(dp[start] != -1) return dp[start];

        int minCuts = Integer.MAX_VALUE;
        for(int end = start; end<n; end++){
            if(isPallindrome(s, start, end)){
                int cuts = 1 + helper(end+1,s,dp);
                minCuts = Math.min(minCuts,cuts);
            }
        }
        return dp[start] = minCuts;
    }
    private boolean isPallindrome(String s, int start, int end){
        while(start<end){
            if(s.charAt(start) != s.charAt(end))return false;
            start++;
            end--;
        }
        return true;
    }
    public int tabu(String s){
        int n = s.length();
        int[] dp = new int[n+1];
        dp[n] = 0; //base case : no cuts needed beyond last index
        for(int i= n-1; i>=0; i--){
            int minCuts = Integer.MAX_VALUE;
            for(int j = i; j<n; j++){
                if(isPallindrome(s, i,j)){
                    minCuts = Math.min(minCuts, 1+dp[j+1]);
                }
            }
            dp[i] = minCuts;
        }
        return dp[0]-1;
    }
}
