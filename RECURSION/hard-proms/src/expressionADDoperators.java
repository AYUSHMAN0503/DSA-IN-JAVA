//https://leetcode.com/problems/expression-add-operators/
import java.util.*;

public class expressionADDoperators {
    public List<String> addOperators(String num, int target) {
        List<String> ans = new ArrayList<>();
        backtrack(num, target, 0, "", 0,0, ans);
        return ans;
    }
    private void backtrack(String num, int target, int index, String expression, long currentValue, long previousOperand, List<String> ans){
        if(index == num.length()){
            if(currentValue == target){
                ans.add(expression);
            }
            return;
        }
        for(int i = index; i<num.length(); i++){
            if(i!=index && num.charAt(index) == '0'){
                break;
            }
            String currentString = num.substring(index, i+1);
            long currentNumber = Long.parseLong(currentString);

            //first number
            if(index == 0){
                backtrack(num, target, i+1, currentString, currentNumber, currentNumber, ans);
            }else {
                // +
                backtrack(num, target, i + 1, expression + "+" + currentString, currentValue + currentNumber, currentNumber, ans
                );
                // -
                backtrack(num, target, i + 1, expression + "-" + currentString, currentValue - currentNumber, -currentNumber, ans
                );
                // *
                backtrack(num, target, i + 1, expression + "*" + currentString, currentValue - previousOperand + previousOperand * currentNumber,
                        previousOperand * currentNumber,
                        ans
                );
            }
        }
    }
}
