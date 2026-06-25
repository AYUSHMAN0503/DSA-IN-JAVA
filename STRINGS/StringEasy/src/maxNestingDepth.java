//https://leetcode.com/problems/maximum-nesting-depth-of-the-parentheses/description/

public class maxNestingDepth {
    public int maxDepth(String s){
        int maxDepth=0;
        int currentDepth = 0;
        for (char ch : s.toCharArray()){
            if(ch == '('){
                currentDepth++;
                maxDepth = Math.max(maxDepth, currentDepth);
            } else if(ch == ')'){
                currentDepth--;
            }
        }
        return maxDepth;
    }

    public static void main(String[] args) {
        String s = "((((sga))))";
        maxNestingDepth sol = new maxNestingDepth();
        System.out.println(sol.maxDepth(s));
    }
}
