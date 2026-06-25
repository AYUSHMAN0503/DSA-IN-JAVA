import java.util.ArrayList;
import java.util.LinkedList;
import java.util.*;

public class bfs {
    public ArrayList<Integer> bfsOfGraph(int V, ArrayList<ArrayList<Integer>> adj){
        //V: total number of vertices (nodes).
        //adj: adjacency list representing the graph.
        //Returns a list of nodes in the order of BFS traversal.

        ArrayList<Integer> bfs = new ArrayList<>();
        boolean vis[] = new boolean[V];
        Queue<Integer> q = new LinkedList<>();

        //bfs: stores result of BFS traversal.
        //vis[]: tracks which nodes are already visited (to avoid cycles or repeated visits).
        //q: queue used for BFS (FIFO structure).

        q.add(0);
        vis[0] = true;

        while(!q.isEmpty()){
            Integer node = q.poll(); //poll(): Retrieves and removes the first element of the queue.


            bfs.add(node); // Keep running until queue is empty.

            for (Integer it: adj.get(node)) {
                if (!vis[it]) {
                    vis[it] = true;
                    q.add(it);
                }
            }
        }
        return bfs;
    }

    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            adj.add(new ArrayList<>());
        }
        adj.get(0).add(1);
        adj.get(1).add(0);
        adj.get(0).add(4);
        adj.get(4).add(0);
        adj.get(1).add(2);
        adj.get(2).add(1);
        adj.get(1).add(3);
        adj.get(3).add(1);

        bfs s1 = new bfs();
        ArrayList<Integer> ans = s1.bfsOfGraph(5, adj);
        int n = ans.size();
        for (int i = 0; i < n; i++) {
            System.out.print(ans.get(i) + " ");
        }
    }
}