// lc 131
//Time: Exponential in worst case: O(2ⁿ), since each character may or may not be the end of a palindrome.
//
//Space: O(n) recursion + O(k) result, where k is number of valid partitions.
import java.util.*;

public class pallindromePartition {
    public List<List<String>> partition(String s){
        List<List<String>> result = new ArrayList<>();
        backtrack(0,s,new ArrayList<>(),result);
        return result;
    }
    private void backtrack(int start, String s, List<String> path, List<List<String>> result){
        if(start == s.length()){
            result.add(new ArrayList<>(path));
            return;
        }
        for(int end =start; end<s.length(); end++){
            if(isPallindrome(s,start,end)){
                path.add(s.substring(start,end+1));
                backtrack(end+1, s, path,result);
                path.remove(path.size()-1);
            }
        }

    }
    private boolean isPallindrome(String s, int left, int right){
        while(left<right){
            if(s.charAt(left++) != s.charAt(right--))return false;
        }
        return true;
    }
}
