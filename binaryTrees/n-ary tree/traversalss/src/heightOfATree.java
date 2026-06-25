import java.util.*;

public class heightOfATree {
    int dfs(int node, int parent, List<List<Integer>> tree){
        int height = 0;
        for(int child: tree.get(node)){
            if(child == parent) continue;
            height = Math.max(height, dfs(child, node, tree));
        }
        return 1 + height;
    }
    int dfsPrac(int node, int parent, List<List<Integer>> tree){
        int height = 0;
        for(int child: tree.get(node)){
            if(child == parent) continue;
            height = Math.max(height, dfsPrac(child, node, tree));
        }
        return 1+height;
    }
}
