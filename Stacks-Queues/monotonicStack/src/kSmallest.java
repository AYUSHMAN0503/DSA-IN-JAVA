//https://leetcode.com/problems/remove-k-digits/submissions/1689855668/
//O(n) in both cases
// use monotonic increasing stack........
import java.util.*;
public class kSmallest {
    public String removeKdigits(String num, int k) {
        int n = num.length();
        Stack<Character> stack = new Stack<>();

        // corner
        if(k==n) return "0";

        int i =0;
        while(i<num.length()){
            while(k>0 && !stack.isEmpty() && stack.peek()>num.charAt(i)){
                stack.pop();
                k--;
            }
            stack.push(num.charAt(i));
            i++;
        }
        // case alike "222"
        while(k>0){
            stack.pop();
            k--;
        }
        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()){
            sb.append(stack.pop());
        }
        sb.reverse();
        //remove all 0s
        while(sb.length()>1 && sb.charAt(0) == '0'){
            sb.deleteCharAt(0);
        }
        return sb.isEmpty() ? "0": sb.toString();
    }
}

/*| Step | Stack         | k | Action            |
| ---- | ------------- | - | ----------------- |
| 0    | \[]           | 3 | Push '1'          |
| 1    | \[1]          | 3 | Push '4'          |
| 2    | \[1, 4]       | 2 | Pop '4', push '3' |
| 3    | \[1, 3]       | 1 | Pop '3', push '2' |
| 4    | \[1, 2]       | 1 | Push '2'          |
| 5    | \[1, 2, 2]    | 0 | Pop '2', push '1' |
| 6    | \[1, 2, 1, 9] | 0 | Push '9'          |

num = "1432219"
k = 3

 */