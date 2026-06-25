import java.util.*;
import imp.DSUbySize;


public class mostStonesRemovedWithSameRowOrColumn {
    public int removeStones(int[][] stones) {
        int n = stones.length;
        int maxRow = 0;
        int maxCol = 0;
        for(int i = 0; i < n; i++){
            maxRow = Math.max(maxRow, stones[i][0]);
            maxCol = Math.max(maxCol, stones[i][1]);
        }
        DSUbySize ds = new DSUbySize(maxRow + maxCol + 1);
        HashMap<Integer,Integer> stoneNodes = new HashMap<>();
        for(int i = 0; i < n; i++){
            int nodeRow = stones[i][0];
            int nodeCol = stones[i][1] + maxRow + 1;
            ds.UnionBySize(nodeRow, nodeCol);
            stoneNodes.put(nodeRow, 1);
            stoneNodes.put(nodeCol, 1);
        }
        int cnt = 0;
        for(int node : stoneNodes.keySet()){
            if(ds.findUPar(node) == node){
                cnt++;
            }
        }
        return n - cnt;
    }
}
