// https://leetcode.com/problems/word-ladder-ii/

import java.util.*;

public class wordLadderII {
    // global vars to store final answers and level map
    static List<List<String>> ans;
    static Map<String, Integer> levelMap;
    static String begin; // will store beginWord globally

    // helper dfs to backtrack all shortest paths
    private void dfs(String word, List<String> path) {
        // base case: reached the beginWord → reverse + store
        if (word.equals(begin)) {
            List<String> temp = new ArrayList<>(path);
            Collections.reverse(temp);
            ans.add(temp);
            return;
        }

        int lvl = levelMap.get(word);
        char[] arr = word.toCharArray();

        // explore all one-letter transformations (reverse direction)
        for (int i = 0; i < arr.length; i++) {
            char original = arr[i];
            for (char ch = 'a'; ch <= 'z'; ch++) {
                if (ch == original) continue;
                arr[i] = ch;
                String next = new String(arr);

                // check if next is one level earlier in the shortest path
                if (levelMap.containsKey(next) && levelMap.get(next) + 1 == lvl) {
                    path.add(next);
                    dfs(next, path);
                    path.remove(path.size() - 1);
                }
            }
            arr[i] = original;
        }
    }

    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        Set<String> wordSet = new HashSet<>(wordList);
        ans = new ArrayList<>();
        if (!wordSet.contains(endWord)) return ans;

        begin = beginWord;
        levelMap = new HashMap<>();
        Queue<Pair> q = new LinkedList<>();

        // start BFS from beginWord
        q.add(new Pair(beginWord, 1));
        levelMap.put(beginWord, 1);
        wordSet.remove(beginWord);

        while (!q.isEmpty()) {
            Pair curr = q.poll();
            String word = curr.word;
            int lvl = curr.steps;
            if (word.equals(endWord)) break;

            char[] arr = word.toCharArray();
            for (int i = 0; i < arr.length; i++) {
                char original = arr[i];
                for (char ch = 'a'; ch <= 'z'; ch++) {
                    if (ch == original) continue;
                    arr[i] = ch;
                    String newWord = new String(arr);

                    // valid next word
                    if (wordSet.contains(newWord)) {
                        wordSet.remove(newWord);
                        q.add(new Pair(newWord, lvl + 1));
                        levelMap.put(newWord, lvl + 1);
                    }
                }
                arr[i] = original;
            }
        }

        // run DFS only if endWord is reachable
        if (levelMap.containsKey(endWord)) {
            List<String> path = new ArrayList<>();
            path.add(endWord);
            dfs(endWord, path);
        }

        return ans;
    }

    // helper class to store (word, steps)
    static class Pair {
        String word;
        int steps;
        Pair(String w, int s) {
            word = w;
            steps = s;
        }
    }
}
