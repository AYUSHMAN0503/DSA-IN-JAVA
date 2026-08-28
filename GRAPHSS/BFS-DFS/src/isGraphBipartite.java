//https://leetcode.com/problems/is-graph-bipartite/description/
import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.StringTokenizer;

public class isGraphBipartite {
    public boolean isBipartite(int[][] graph) {
        int V = graph.length;
        int[] color = new int[V];
        Arrays.fill(color, -1);
        /*
            -1 = uncolored
            0 = color 0
            1 = color 1
        */
        for (int i = 0; i < V; i++) {
            if(color[i] == -1){ // -1 means this node hasn't been assigned a color yet........
                if(!dfs(i,0,color,graph)) return false;
            }
        }
        return true;
    }
    private boolean dfs(int node, int col, int[] color, int[][] graph){
        color[node] = col;
        for( int it: graph[node]){
            // if uncolored
            if(color[it] == -1){
                if(dfs(it, 1-col, color, graph) == false) return false;
            }
            else if(color[it] == col){ //previously colored and have the same color
                return false;
            }
        }
        return true;
    }
}
class SamsungSol{
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int T = Integer.parseInt(st.nextToken());
        for(int t= 0; t<T; t++){
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

            for(int i =0; i<N; i++){
                adj.add(new ArrayList<>());
            }
            for(int i = 0; i<N; i++){
                st = new StringTokenizer(br.readLine());
                int K = Integer.parseInt(st.nextToken());
                for(int j =0; j<K; j++){
                    int neighbour = Integer.parseInt(st.nextToken());
                    adj.get(i).add(neighbour);
                }
            }
            int V = adj.size();
            int[] color = new int[V];
            Arrays.fill(color, -1);
            boolean isBipartite = true;
            for(int i = 0; i<V; i++){
                if(color[i] == -1){
                    if(!dfs(i, 0, color, adj)){
                        isBipartite = false;
                    }
                }
            }
            System.out.println(isBipartite);
        }
    }
    static boolean dfs(int node, int col, int[] color, ArrayList<ArrayList<Integer>> adj){
        color[node] = col;
        for(int it: adj.get(node)){
            if(color[it] == -1){
                if(dfs(it, 1-col, color, adj) == false)return false;
            }
            else if(color[it] == col){
                return false;
            }
        }
        return true;
    }
}