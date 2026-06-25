import java.util.*;

public class dfs {
    void preorder(int node, int parent, List<List<Integer>> tree){
        System.out.print(node + "");
        for(int child: tree.get(node)){
            if(child == parent) continue;
            preorder(child, node, tree);
        }
    }
    void postorder(int node, int parent, List<List<Integer>> tree){
        for(int child: tree.get(node)){
            if(child == parent) continue;
            postorder(child, node, tree);
        }
        System.out.print(node+" ");
    }
}
