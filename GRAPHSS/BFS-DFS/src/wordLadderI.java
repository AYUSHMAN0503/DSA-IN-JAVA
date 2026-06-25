//https://leetcode.com/problems/word-ladder/description/

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.*;

public class wordLadderI {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> wordSet = new HashSet<>(wordList);
        if(!wordSet.contains(endWord)) return 0;

        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(beginWord, 1));

        while(!q.isEmpty()){
            Pair curr = q.poll();
            String word = curr.word;
            int level = curr.steps;

            if(word.equals(endWord)) return level;

            char[] arr = word.toCharArray();
            for (int i = 0; i < arr.length; i++) {
                char original = arr[i];
                for(char ch = 'a'; ch<= 'z'; ch++){
                    if(ch == original) continue; // skip same letters...
                    arr[i] = ch;
                    String newWord = new String(arr);

                    if(wordSet.contains(newWord)){
                        wordSet.remove(newWord); // basically mark as visited
                        q.add(new Pair(newWord, level+1));
                    }
                }
                arr[i] = original; // restore
            }
        }
        return 0; // no path found
    }
    //helper class to store(word, steps)
    static class Pair{
        String word;
        int steps;
        Pair(String w, int s){
            word = w;
            steps = s;
        }
    }
}
