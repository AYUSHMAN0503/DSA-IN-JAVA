//https://www.geeksforgeeks.org/problems/longest-k-unique-characters-substring0853/1

import java.util.*;

public class atmostKDistinct {
    public int longestKSubstr(String s, int k) {
        if(s == null || k ==0) return -1;
        int n = s.length();

        // sliding window
        Map<Character, Integer> freq = new HashMap<>();
        int left = 0, maxLen = -1;

        for(int right = 0; right<n; right++){
            char c = s.charAt(right);
            freq.put(c, freq.getOrDefault(c,0)+1);

            // shrink
            while(freq.size()>k){
                char lef = s.charAt(left);
                freq.put(lef, freq.get(lef)-1);
                if(freq.get(lef) == 0){
                    freq.remove(lef);
                }
                left++;
            }
            if(freq.size() == k){
                maxLen = Math.max(maxLen, right-left+1);
            }
        }
        return maxLen;
    }
}
