import java.io.BufferedReader;
import java.io.*;
import java.util.StringTokenizer;

public class numberOfProvinces {
    public int findCircleNum(int[][] isConnected){
        int n = isConnected.length;
        boolean[] vis = new boolean[n];
        int cnt = 0;

        for(int i =0; i<n; i++){
            if(!vis[i]){
                cnt++;
                dfs(i, isConnected, vis,n);
            }
        }
        return cnt;
    }
    public void dfs(int node, int[][] isConnected, boolean[] vis,int n){
        vis[node] = true;
        for(int i =0; i<n; i++){
            if(!vis[i] && isConnected[node][i] == 1){
                dfs(i, isConnected, vis, n);
            }
        }
    }
}
//class Samsung{
//    public static void main(String[] args) throws Exception{
//        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//        for(int t = 1; t<=10; t++){
//            int n = Integer.parseInt(br.readLine());
//            int[][] isConnected = new int[n][n];
//            for(int i =0; i<n; i++){
//                StringTokenizer st = new StringTokenizer(br.readLine());
//                for(int j = 0; j<n; j++){
//                    isConnected[i][j] = Integer.parseInt(st.nextToken());
//                }
//            }
//            boolean[] vis = new boolean[n];
//            int cnt = 0;
//            for(int i =0; i<n;i++){
//                if(!vis[i]){
//                    cnt++;
//                    dfs(i, isConnected, vis, n);
//                }
//            }
//            System.out.println("#" + t + " " + cnt);
//        }
//    }
//    static void dfs(int node, int[][] isConnected, boolean[] vis, int n){
//        vis[node] = true;
//        for(int i =0;i<n;i++){
//            if(!vis[i] && isConnected[node][i] == 1){
//                dfs(i, isConnected, vis,n);
//            }
//        }
//    }
//}