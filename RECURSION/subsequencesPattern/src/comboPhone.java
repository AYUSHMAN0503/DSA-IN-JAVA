//https://leetcode.com/problems/letter-combinations-of-a-phone-number/
import java.util.*;
public class comboPhone {

    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();

        if(digits == null|| digits.length() == 0) return result;
        String[] phoneMap = {"",     // 0
                "",     // 1
                "abc",  // 2
                "def",  // 3
                "ghi",  // 4
                "jkl",  // 5
                "mno",  // 6
                "pqrs", // 7
                "tuv",  // 8
                "wxyz"  // 9
        };
        backtrack(0, digits, new StringBuilder(), phoneMap, result);
        return result;
    }
    private void backtrack(int index, String digits, StringBuilder path, String[]phoneMap, List<String> result){
        if(index == digits.length()){
            result.add(path.toString());
            return;
        }
        String letters = phoneMap[digits.charAt(index) - '0'];
        for(char letter : letters.toCharArray()){
            path.append(letter);
            backtrack(index+1, digits, path, phoneMap, result);
            path.deleteCharAt(path.length()-1);
        }
    }
}
