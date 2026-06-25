package imp;

import java.util.ArrayList;
import java.util.List;

public class DSUbyRank {
    List<Integer> rank = new ArrayList<>();
    List<Integer> parent = new ArrayList<>();
    public DSUbyRank(int n){
        for (int i = 0; i <= n; i++) {
            rank.add(0);
            parent.add(i);
        }
    }

    public int findUPar(int node){
        if(node == parent.get(node)){
            return node;
        }
        //ulp is ultimate parent
        int ulp = findUPar(parent.get(node));
        parent.set(node, ulp); // it points to the ultimate parent
        return parent.get(node); // returns the ulp
    }
    public void unionByRank(int u, int v){
        int ulp_u = findUPar(u);
        int ulp_v = findUPar(v);
        if(ulp_u == ulp_v) return;
        if(rank.get(ulp_u)<rank.get(ulp_v)){
            parent.set(ulp_u, ulp_v);
        } else if(parent.get(ulp_v)<rank.get(ulp_u)){
            parent.set(ulp_v,ulp_u);
        } else{
            parent.set(ulp_v, ulp_u); // makes ulp u the parent of ulp v
            int rankU = rank.get(ulp_u);
            rank.set(ulp_u, rankU+1);
        }
    }
}
