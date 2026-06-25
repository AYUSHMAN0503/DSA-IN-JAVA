import java.util.*;
import java.io.*;

class Solution {
    public String findOrder(String[] words) {
        int n = words.length;
        // Step 1: Initialize adjacency list for 26 possible letters
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < 26; i++){
            adj.add(new ArrayList<>());
        }
        int[] indegree = new int[26];
        Arrays.fill(indegree, -1); // -1 means this character is not even present
        // Mark present characters
        for(String w : words){
            for(char c : w.toCharArray()){
                indegree[c - 'a'] = 0;
            }
        }
        // Step 2: Build graph by comparing adjacent words
        for(int i = 0; i < n-1; i++){
            String w1 = words[i];
            String w2 = words[i+1];

            // Check prefix issue
            if(w1.length() > w2.length() && w1.startsWith(w2)) {
                return ""; // invalid ordering
            }

            int len = Math.min(w1.length(), w2.length());
            for(int j = 0; j < len; j++){
                char c1 = w1.charAt(j);
                char c2 = w2.charAt(j);
                if(c1 != c2){
                    adj.get(c1 - 'a').add(c2 - 'a');
                    indegree[c2 - 'a']++; // c1 → c2
                    break;
                }
            }
        }

        // Step 3: Kahn’s BFS (Topological Sort)
        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < 26; i++){
            if(indegree[i] == 0) q.add(i);
        }
        StringBuilder order = new StringBuilder();

        while(!q.isEmpty()){
            int node = q.poll();
            order.append((char)(node + 'a'));

            for(int neigh : adj.get(node)){
                indegree[neigh]--;
                if(indegree[neigh] == 0){
                    q.add(neigh);
                }
            }
        }

        // Step 4: Validate — ensure all present chars are used
        for(int x : indegree){
            if(x > 0) return ""; // cycle detected → invalid order
        }

        return order.toString();
    }
}
class Samsung{
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int T = Integer.parseInt(st.nextToken());
        for(int t = 0; t < T; t++){
            int N = Integer.parseInt(br.readLine());
            String[] words = new String[N];
            st = new StringTokenizer(br.readLine());

            for(int i = 0; i < N; i++){
                words[i] = st.nextToken();
            }

            ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
            for(int i = 0; i < 26; i++){
                adj.add(new ArrayList<>());
            }

            int[] indegree = new int[26];
            Arrays.fill(indegree, -1);

            // mark characters present
            for(String w : words){
                for(char c : w.toCharArray()){
                    indegree[c - 'a'] = 0;
                }
            }

            // build graph
            for(int i = 0; i < N - 1; i++){
                String w1 = words[i];
                String w2 = words[i + 1];
                int len = Math.min(w1.length(), w2.length());

                boolean found = false;
                for(int j = 0; j < len; j++){
                    char c1 = w1.charAt(j);
                    char c2 = w2.charAt(j);
                    if(c1 != c2){
                        adj.get(c1 - 'a').add(c2 - 'a');
                        indegree[c2 - 'a']++;
                        found = true;
                        break;
                    }
                }
                // prefix invalid case
                if(!found && w1.length() > w2.length()){
                    System.out.println("#" + (t+1) + " \"\"");
                    continue;
                }
            }

            Queue<Integer> q = new LinkedList<>();
            for(int i = 0; i < 26; i++){
                if(indegree[i] == 0){
                    q.add(i);
                }
            }

            StringBuilder ans = new StringBuilder();
            while(!q.isEmpty()){
                int curr = q.poll();
                ans.append((char)(curr + 'a'));
                for(int next : adj.get(curr)){
                    indegree[next]--;
                    if(indegree[next] == 0){
                        q.add(next);
                    }
                }
            }

            boolean valid = true;
            for(int i = 0; i < 26; i++){
                if(indegree[i] > 0){
                    valid = false;
                    break;
                }
            }
            if(valid){
                System.out.println("#" + (t+1) + " " + ans.toString());
            }
            else{
                System.out.println("#" + (t+1) + " \"\"");
            }
        }
    }
}