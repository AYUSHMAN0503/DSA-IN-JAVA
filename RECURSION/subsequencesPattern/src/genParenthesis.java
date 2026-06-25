//https://leetcode.com/problems/generate-parentheses/
import java.util.*;
//O(n*4^n)

public class genParenthesis {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        backtrack(result, "", 0,0,n);
        return result;
    }
    private void backtrack(List<String> result, String current, int open, int close, int max){
                /*    result ==	List that stores all valid strings of well-formed parentheses
            current	== The string built so far during the recursion
            open ==	Number of '(' used in current
            close == Number of ')' used in current
            max	Total pairs of parentheses to be used (equal to input n)*/
        // when string is of length 2*n
        if(current.length() == max*2){
            result.add(current);
            return;
        }
        // add '(' if we still have remaining
        if(open<max){
            backtrack(result, current + "(", open+1, close, max);

        }
        // add ')' only if it wont exceed the number of open '('
        if(close<open){
            backtrack(result, current+")", open, close+1, max);
        }
    }
}
