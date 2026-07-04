import java.util.*;

public class powerSet {
    public List<String> powerSet(String s) {
        int n = s.length();
        List<String> result = new ArrayList<>();
        recursion(result, "", 0, s, n);
        Collections.sort(result);
        return result;
    }
    public void recursion(List<String> result, String word, int index, String s, int n){
        if(index == n){
            result.add(word);
            return;
        }
        //pick case
        recursion(result, word + s.charAt(index), index+1, s, n);
        //not pick case
        recursion(result, word, index+1, s, n);
    }
}
