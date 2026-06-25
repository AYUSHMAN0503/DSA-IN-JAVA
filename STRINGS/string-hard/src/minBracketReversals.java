//https://leetcode.com/problems/minimum-add-to-make-parentheses-valid/description/

public class minBracketReversals {
    public int minAddToMakeValid(String s) {
        int openBrackets = 0;
        int closeBrackets =0;
        for(char ch:s.toCharArray()){
            if(ch == '('){
                openBrackets++;
            } else{
                if(openBrackets>0){
                    openBrackets--;
                } else{
                    closeBrackets++;
                }
            }
        }
        if((openBrackets+closeBrackets)%2 != 0)return -1;
        return (openBrackets+1)/2 + (closeBrackets+1)/2;
    }
    public int minAddToMakeValidLC(String s){
        int open  = 0;
        int add = 0;
        for(char ch: s.toCharArray()){
            if(ch == '('){
                open++;
            } else{
                if(open>0){
                    open--;
                } else{
                    add++;
                }
            }
        }
        return add+open;
    }
}
