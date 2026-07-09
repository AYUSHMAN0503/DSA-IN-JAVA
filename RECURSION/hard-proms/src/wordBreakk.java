//https://www.geeksforgeeks.org/problems/word-break1352/1

import java.util.HashSet;

public class wordBreakk {
    public boolean wordBreak(String s, String[] dictionary) {
        HashSet<String> set = new HashSet<>();
        for(String word: dictionary){
            set.add(word);
        }
        return solve(0, s, set);
    }
    public boolean solve(int index, String s, HashSet<String> set){
        if(index == s.length()){
            return true;
        }
        for(int i = index; i< s.length(); i++){
            String word = s.substring(index, i+1);
            if(set.contains(word)){
                if(solve(i+1, s, set)){
                    return true;
                }
            }
        }
        return false;
    }

}
