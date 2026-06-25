import java.util.Stack;

public class PostToPre {
    public String postToPree(String postfix){
        Stack<String> s = new Stack<>();
        int n = postfix.length();

        // traverse the postfix from left to right
        for(int i =0; i<n; i++){
            char c = postfix.charAt(i);

            //if the char is operand put to stack
            if(Character.isLetterOrDigit(c)){
                s.push(String.valueOf(c));
            } else {
                //pop two operands
                String op1 = s.pop();
                String op2 = s.pop();

                s.push(c+op1+op2);
            }
        }
        return s.peek();
    }

    public static void main(String[] args) {
        PostToPre sol = new PostToPre();
        String postfix = "ABC/-AK/L-*";
        System.out.println("Prefix Expression: " + sol.postToPree(postfix));
    }
}
