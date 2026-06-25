//https://www.geeksforgeeks.org/problems/infix-to-postfix-1587115620/1

import java.util.*;

public class infTOpost {
    public static String infixToPostfix(String s){
        StringBuilder result = new StringBuilder();
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            // if operand add to result
            if(Character.isLetterOrDigit(ch)){
                result.append(ch);
            }
            // if '(' push to stack
            else if (ch == '('){
                stack.push(ch);
            }
            else if (ch == ')'){
                while(!stack.isEmpty() && stack.peek()!= '('){
                    result.append(stack.peek());
                    stack.pop();
                }
                stack.pop();
            }
            else {
                while(!stack.isEmpty() && precedence(s.charAt(i)) <= precedence(stack.peek())){
                    result.append(stack.peek());
                    stack.pop() ;
                }
                stack.push(ch);
            }
        }
        // Pop any remaining operators
        while(!stack.isEmpty()){
            result.append(stack.peek());
            stack.pop();
        }
        return result.toString();
    }

    static int precedence(char ch){
        switch (ch){
            case '+': case '-': return 1;
            case '*' : case '/': return 2;
            case '^': return 3;
        }
        return -1;
    }
}
