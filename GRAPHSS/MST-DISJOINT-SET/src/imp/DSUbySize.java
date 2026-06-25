package imp;

import java.util.ArrayList;
import java.util.List;

public class DSUbySize {
    List<Integer> parent = new ArrayList<>();
    public List<Integer> size = new ArrayList<>();
    public DSUbySize(int n){
        for (int i = 0; i < n; i++) {
            size.add(1);
            parent.add(i);
        }
    }
    public int findUPar(int node){
        if(node == parent.get(node)){
            return node;
        }
        int ulp = findUPar(parent.get(node));
        parent.set(node, ulp);
        return parent.get(node);
    }
    public void UnionBySize(int u, int v){
        int ulp_u = findUPar(u);
        int ulp_v = findUPar(v);
        if(ulp_u == ulp_v) return;
        if(size.get(ulp_u) < size.get(ulp_v)){
            parent.set(ulp_u, ulp_v);
            size.set(ulp_v, size.get(ulp_u) + size.get(ulp_v));
        } else{
            parent.set(ulp_v, ulp_u);
            size.set(ulp_u, size.get(ulp_u) + size.get(ulp_v));
        }
    }
}
