import imp.DSUbySize;
import java.util.*;

public class numIslandsII {
    public List<Integer> numIslands(int n, int m, int[][] operators){
        DSUbySize ds = new DSUbySize(n*m);
        int[][] vis = new int[n][m];
        int cnt = 0;
        List<Integer> ans = new ArrayList<>();
        int len = operators.length;
        for(int i =0; i<len; i++){
            int row = operators[i][0];
            int col = operators[i][1];
            if(vis[row][col] == 1) {
                ans.add(cnt);
                continue;
            }
            vis[row][col] = 1;
            cnt++;
            int[] dr = {-1,0,1,0};
            int[] dc = {0,1,0,-1};
            for(int j = 0; j<4; j++){
                int adjr = row + dr[j];
                int adjc = col + dc[j];
                if(adjr<n && adjr>=0 && adjc<m && adjc>=0){
                    if(vis[adjr][adjc] == 1){
                        int nodeNo = row*m+col;
                        int adjNodeNO = adjr* m + adjc;
                        if(ds.findUPar(nodeNo) != ds.findUPar(adjNodeNO)){
                            cnt -- ;
                            ds.UnionBySize(nodeNo, adjNodeNO);
                        }
                    }
                }
            }
            ans.add(cnt);
        }
        return ans;
    }
}
