//https://leetcode.com/problems/longest-string-chain/
import java.util.*;

public class longestStringChain {
    // comparator to sort by string length
    static Comparator<String> comp = (s1,s2) -> s1.length()- s2.length();

    static boolean compare(String s1, String s2){
        if(s1.length()!=  1+ s2.length()) return false;
        int first = 0, /* first string*/ second = 0; // second string
        while(first<s1.length()){
            if(second<s2.length() && s1.charAt(first) == s2.charAt(second)){
                first++;
                second++;
            } else{
                first++;
            }
        }
        return first == s1.length() && second == s2.length();
    }
    public int longestStrChain(String[] words) {
        int n = words.length;
        List<String> arr = Arrays.asList(words);
        arr.sort(comp);

        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        int maxi = 1;

        for (int i = 0; i < n; i++) {
            for(int prev = 0; prev<i; prev++){
                if(compare(arr.get(i), arr.get(prev)) && 1 + dp[prev]>dp[i]){
                    dp[i] = 1 + dp[prev];
                }
            }
            maxi = Math.max(maxi, dp[i]);
        }
        return maxi;
    }
}
