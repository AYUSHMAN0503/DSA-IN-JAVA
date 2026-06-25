import java.util.*;

public class bfs {
    void bfs(int root, List<List<Integer>> tree){
        Queue<Integer> q = new LinkedList<>();
        boolean[] visited = new boolean[tree.size()];

        q.add(root);
        visited[root] = true;
        while(!q.isEmpty()){
            int node = q.poll();
            System.out.print(node + " ");

            for(int child: tree.get(node)){
                if(!visited[child]){
                    visited[child] = true;
                    q.add(child);
                }
            }
        }
    }
}
