import java.util.*;
import imp.DSUbySize;

public class mostStonesRemovedWithSameRowOrColumn {
    public int removeStones(int[][] stones) {
        int n = stones.length;
        //  find max row and col number, we need that to create unique dsu indices
        int maxRow = 0;
        int maxCol = 0;
        for(int i = 0; i < n; i++){
            maxRow = Math.max(maxRow, stones[i][0]);
            maxCol = Math.max(maxCol, stones[i][1]);
        }
        // we dont create a dsu node for every stone, instead
        /* Example: maxRow = 2
                 Row 0 →  dsu node 0
                 Row 1 → dsu node 1
                 Row 2 → dsu node 2
                Column 0 → dsu node 3
                Column 1 → dsu node 4 */
        DSUbySize ds = new DSUbySize(maxRow + maxCol + 2);
        HashMap<Integer,Integer> stoneNodes = new HashMap<>(); /*
         Stores only the row/column DSU nodes that actually appear in at least one stone.
         We use HashMap like a Set: stoneNodes.put(node, 1) */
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