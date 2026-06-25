import java.util.Stack;

public class infToPre {
    public static int getPriority(char c){
        if(c == '^'){
            return 3;
        } else if (c == '*' || c == '/'){
            return 2;
        } else if (c == '+' || c == '-'){
            return 1;
        } return 0;
    }
    // Function to convert infix expression to postfix expression
    public static String infixToPostfix(String infix){
        infix = '(' + infix + ')';
        int l = infix.length();
        Stack<Character> stack = new Stack<>();
        StringBuilder res = new StringBuilder();
        for(int i = 0; i<l; i++){
            char c = infix.charAt(i);
            // if the scanned character is an operand, add it to the output.
            if(Character.isLetterOrDigit(c)){
                res.append(c);
            }
            // if scanned op is '('
            else if(c == '('){
                stack.push('(');
            }
            // c is closing bracket, so traverse until you dont a starting bracket
            else if (c == ')'){
                while(stack.peek() != '('){
                    res.append(stack.pop());
                }
                stack.pop();
            }
            else{
                // If an operator is found
                while(!stack.isEmpty() && getPriority(c)<= getPriority(stack.peek())){
                    res.append(stack.peek());
                }
                stack.push(c);
            }
        }
        // Pop all remaining elements from the stack
        while(!stack.isEmpty()){
            res.append(stack.pop());
        }
        return res.toString();
    }
    public static String infixToPrefix(String infix){
        StringBuilder sb = new StringBuilder(infix);
        sb.reverse();
        // Replace '(' with ')' and vice versa
        for (int i = 0; i < sb.length(); i++) {
            if (sb.charAt(i) == '(')
                sb.setCharAt(i, ')');
            else if (sb.charAt(i) == ')')
                sb.setCharAt(i, '(');
        }
        //get the postfix conversion
        String postfix = infixToPostfix(sb.toString());
        return new StringBuilder(postfix).reverse().toString();
    }
}
