//https://leetcode.com/problems/valid-parentheses/description/
// O(n) and O(n)
import java.util.Stack;

public class validParenthesis {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();

        for (char c: s.toCharArray()){
            // open bracket push to stack
            if(c == '(' || c == '{' || c == '['){
                st.push(c);
            }
            // closing bracket
            else {
                if(st.isEmpty()) return false;
                char top = st.pop(); // get the last popped element
                if((c == ')' && top!= '(') ||
                        (c == '}' && top!='{') ||
                        (c == ']' && top!= '[')){
                    return false;
                }
            }
        }
//        final check: stack must be empty
        return st.isEmpty();
    }
}
