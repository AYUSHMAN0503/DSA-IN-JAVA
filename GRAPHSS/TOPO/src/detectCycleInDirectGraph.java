//https://www.geeksforgeeks.org/problems/detect-cycle-in-a-directed-graph/1

import java.util.*;

public class detectCycleInDirectGraph {
    public boolean isCyclic(int V, List<List<Integer>> adj){
        int[] inDegree = new int[V];
        // Calculate indegree of each node
        for(int i = 0; i<V; i++){
            for(int it: adj.get(i)){
                inDegree[it]++;
            }
        }

        // queue and add elememts whose indegree is 0
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < V; i++) {
            if(inDegree[i] == 0)
                q.add(i);
        }

        //counter to track processed nodes
        int count = 0;

        //perform bfs using kahn algorithm
        while (!q.isEmpty()){
            int node = q.poll();
            count++; // increment processed node count
            //reduce indegree of of neighbours
            for(int it: adj.get(node)){
                inDegree[it]--;

                //if indegree becomes 0, add to queue
                if(inDegree[it] == 0)
                    q.add(it);
            }
        }
        return count != V;// return true if cycle exists
    }

    // if adj list aint given and you have to build adj using [][]. this is a gfg format where, V = 5
    //E = 3
    //edges = {
    //  {3,0},
    //  {4,2},
    //  {1,2}
    //}, this means 3 → 0
    //4 → 2
    //1 → 2
    public boolean isCycclicc(int V, int[][] edges){
        // Step 1: Build adjacency list
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < V; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] edge : edges){
            adj.get(edge[0]).add(edge[1]);
        }
        // Step 2: Compute indegree
        int[] indegree = new int[V];
        for(int i = 0; i < V; i++){
            for(int it : adj.get(i)){
                indegree[it]++;
            }
        }
        // Step 3: Push indegree 0 nodes into queue
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < V; i++){
            if(indegree[i] == 0){
                q.add(i);
            }
        }
        // Step 4: BFS topo sort
        int cnt = 0;
        while(!q.isEmpty()){
            int node = q.poll();
            cnt++;
            for(int it : adj.get(node)){
                indegree[it]--;
                if(indegree[it] == 0){
                    q.add(it);
                }
            }
        }
        // Step 5: Cycle check
        return cnt != V;
    }

}
