import java.util.*;
import imp.DSUbySize;
import java.io.*;

public class makingALargeIsland {
    public int largestIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        //s1: connect all the connected islands
        DSUbySize ds = new DSUbySize(n*m);
        for(int row = 0; row<n; row++){
            for(int col =0; col<m ; col++){
                if(grid[row][col] == 0) continue;
                int[] dr = {-1,0,1,0};
                int[] dc = {0,1,0,-1};
                for(int ind = 0; ind<4; ind++){
                    int nrow = row + dr[ind];
                    int ncol = col + dc[ind];

                    if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && grid[nrow][ncol] == 1){
                        int nodeNo = row*m+col;
                        int adNodeNo = nrow*m+ncol;
                        ds.UnionBySize(nodeNo, adNodeNo);
                    }
                }
            }
        }
        //step 2 :it is about flipping 0 -> 1. max of one allowed.
        int max= 0;
        for(int row = 0; row<n; row++){
            for(int col =0; col<m ; col++){
                if(grid[row][col] == 1) continue;
                int[] dr = {-1,0,1,0};
                int[] dc = {0,1,0,-1};
                HashSet<Integer> set = new HashSet<>(); // counts elements belonging to island only once
                for(int ind = 0; ind<4; ind++){
                    int nrow = row + dr[ind];
                    int ncol = col + dc[ind];
                    if(nrow>=0 && nrow<n && ncol>=0 && ncol<m){
                        if(grid[nrow][ncol] == 1){
                            set.add(ds.findUPar(nrow*m+ncol));
                        }
                    }
                }
                int sizeT = 0; //"How many 1s will be in the island if I turn this current 0 into 1?"
                for(Integer parents: set){
                    sizeT+=ds.size.get(parents);
                }
                max = Math.max(max, sizeT+1);
            }
        }
        //step - 3 : handle case when NO zero exists
        for(int cellNo = 0; cellNo<n*m; cellNo++){
            max = Math.max(max, ds.size.get(ds.findUPar(cellNo)));
        }
        return max;
    }
}

