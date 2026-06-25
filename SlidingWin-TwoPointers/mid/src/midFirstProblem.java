//https://leetcode.com/problems/longest-substring-without-repeating-characters/

import java.util.*;

//O(2N) time complexity because right is going to visit all strings and left might too in extreme worst case scenario

//O(n) space complexity because we are using a hashSet..

public class midFirstProblem {
    public int lengthOfLongestSubstring(String s) {
        if(s.length() == 0) return 0;
        int maxi = Integer.MIN_VALUE;
        Set<Character> hm = new HashSet<>();
        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            if(hm.contains(s.charAt(right))){
                while(left<right && hm.contains(s.charAt(right))){
                    hm.remove(s.charAt(left));
                    left++;
                }
            }
            hm.add(s.charAt(right));
            maxi = Math.max(maxi, right-left+1);
        }
        return maxi;
    }
    // make a map, character with integer of last seen
    // make left directly jump
    //O(n) in both cases
    public int lengthOfLongestSubstringMO(String s){
        HashMap<Character, Integer> map = new HashMap<>();
        int left = 0;
        int right =0;
        int len = 0;
        int n = s.length();
        while(right<n){
            if (map.containsKey(s.charAt(right))) left = Math.max(map.get(s.charAt(right))+1, left);
            map.put(s.charAt(right), right);
            len = Math.max(len, right-left+1);
            right++;
        }
        return len;

    }
}
