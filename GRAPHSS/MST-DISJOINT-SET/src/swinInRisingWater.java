import java.util.*;
import java.util.PriorityQueue;
import imp.DSUbySize;

public class swinInRisingWater {
    public int swimInWater(int[][] grid){
        int n = grid.length;
        DSUbySize ds = new DSUbySize(n*n);
        List<int[]>cells = new ArrayList<>();

        for(int i =0; i<n; i++){
            for(int j =0; j<n; j++){
                cells.add(new int[]{grid[i][j], i , j});
            }
        }
        Collections.sort(cells,(a,b)->a[0]-b[0]);
        boolean[][] active = new boolean[n][n];
        int[] dr = {-1,0, 1,0};
        int[] dc = {0,1,0,-1};
        for(int[] cell  : cells){
            int height = cell[0];
            int row = cell[1];
            int col = cell[2];

            active[row][col] = true;

            int nodeNo = row*n+col;
            for(int i =0; i<4; i++){
                int nrow = row + dr[i];
                int ncol = col + dc[i];

                if(nrow>=0 &&  nrow<n && ncol>= 0 &&ncol<n && active[nrow][ncol]){
                    int adjNode = nrow*n+ncol;
                    ds.UnionBySize(nodeNo, adjNode);
                }
            }
            if(ds.findUPar(0) == ds.findUPar(n*n-1)){
                return height;
            }
        }
        return -1;
    }
}
