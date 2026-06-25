//https://codeforces.com/problemset/problem/274/B

import java.util.*;

public class zeroTree {
    static List<List<Integer>> tree;
    static long[] v;

    static long[] dfs(int node, int parent){
        //before looking at children this subtree needs nothing..
        long pos = 0;
        long neg = 0;

        //bottom up dfs-postorder
        for(int child: tree.get(node)){
            //process children, each child returns childRes[0] = pos[child]
            if(child == parent) continue;
            long[] childRes = dfs(child, node);
            //satisfy the worst child
            pos = Math.max(pos,childRes[0]);
            neg = Math.max(neg, childRes[1]);
        }
        long current = v[node] + pos - neg;
        /*v[node] → original value at this node
            pos → how many +1 operations affected it
            neg → how many -1 operations affected it*/

        if(current>0){
            neg += current;
            //Node value is too large
            //We need current many -1 operations
            //These operations must be applied from ancestors
            //So we add them to neg.
        } else if(current <0){
            pos += -current;
            //Node value is too small
            //We need |current| many +1 operations
            //These must also come from ancestors
            //So we add them to pos.
        }
        return new long[]{pos, neg}; /*“If you want my entire subtree to become zero,
        you must apply at least pos many +1 ops and neg many -1 ops.”*/
    }
}
