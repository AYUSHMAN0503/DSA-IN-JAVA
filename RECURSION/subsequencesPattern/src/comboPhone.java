//https://leetcode.com/problems/letter-combinations-of-a-phone-number/
import java.util.*;
public class comboPhone {

    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if(digits == null || digits.isEmpty()){
            return res;
        }
        String[] phoneMap = {
                "", //
                "",//1
                "abc",//2
                "def",//3
                "ghi",
                "jkl",
                "mno",
                "pqrs",
                "tuv",
                "wxyz"//9
        };
        backtrack(0, digits, new StringBuilder(), phoneMap, res);
        return res;
    }
    public void backtrack(int index, String digits, StringBuilder path, String[] phoneMap, List<String> res){
        if(index == digits.length()){
            res.add(path.toString());
            return;
        }
        String letters = phoneMap[digits.charAt(index) - '0'];
        for(int i =0; i<letters.length(); i++){
            char letter = letters.charAt(i);
            path.append(letter);
            backtrack(index+1, digits, path, phoneMap, res);
            path.deleteCharAt(path.length()-1);
        }

    }
}
