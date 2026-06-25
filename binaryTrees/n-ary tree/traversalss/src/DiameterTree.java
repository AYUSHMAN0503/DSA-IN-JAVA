import java.util.*;

public class DiameterTree {
    List<List<Integer>> tree = new ArrayList<>();
    int diameter = 0;

    DiameterTree(int n){
        tree = new ArrayList<>();
        for(int i =0; i<n; i++){
            tree.add(new ArrayList<>());
        }
    }
    void addEdge(int u, int v){
        tree.get(u).add(v);
        tree.get(v).add(u);
    }

    int dfs(int node, int parent){
        int max1 = 0, max2 = 0;
        //max1 → largest height among all child subtrees
        //max2 → second largest height among all child subtrees
        for(int child: tree.get(node)){
            if(child == parent) continue;

            int h = dfs(child, node);
            if(h>max1){
                max2 = max1;
                max1 = h;
            } else if (h>max2){
                max2 = h;
            }
        }
        diameter = Math.max(diameter, max1+max2);
        return 1 + max1;
    }
}
