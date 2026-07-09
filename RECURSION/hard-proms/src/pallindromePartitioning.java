//https://leetcode.com/problems/palindrome-partitioning/
import java.util.*;
//for loop backtracking problem. it is not a pick not pick problem

public class pallindromePartitioning {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        List<String> path = new ArrayList<>();
        backtrack(0,s,path,result);
        return result;
    }
    private void backtrack(int ind, String s, List<String> path, List<List<String>> res){
        if(ind == s.length()){
            res.add(new ArrayList<>(path));
            return;
        }
        for (int i = ind; i < s.length(); i++) {
            if(isPallindrome(s, ind, i)){
                path.add(s.substring(ind, i+1)); //because in java in substring it includes start but not end, hence i+1.
                backtrack(i+1,s, path, res);
                path.remove(path.size()-1);
            }
        }
    }
    private boolean isPallindrome(String s, int start, int end){
        while(start<end){
            if(s.charAt(start)!= s.charAt(end))return false;
            start++;
            end--;
        }
        return true;
    }
}
