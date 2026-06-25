import java.util.*;

public class DPTree {
    int n;
    List<List<Integer>> tree;
    int[] subtreeSize; // dp[node] = size of subtree;
    int[] height; // dp[node] = height of subtree;

    DPTree(int n){
        this.n = n;
        tree = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            tree.add(new ArrayList<>());
        }
        subtreeSize = new int[n];
        height = new int[n];
    }
    void addEdge(int u, int v){
        tree.get(u).add(v);
        tree.get(v).add(u);
    }
    void dfs(int node, int parent){
        subtreeSize[node] = 1;
        height[node] = 0;

        for(int child: tree.get(node)){
            if(child == parent) continue;

            dfs(child, node);

            subtreeSize[node] += subtreeSize[child];
            height[node] = Math.max(height[node], height[child]);
        }
        height[node] += 1; //include current node..
    }
}
