import java.util.List;

public class entrytimeEuler {
    static int timer = 0;
    static int[] tin, tout, flat;
    static List<List<Integer>> tree;
    static void dfsEntry(int node, int parent){
        tin[node] = timer;
        flat[timer] = node;
        timer++;

        for(int child: tree.get(parent)){
            if(child == parent){
                continue;
            }
            dfsEntry(child, node);
        }
        tout[node] = timer - 1;
    }
}
