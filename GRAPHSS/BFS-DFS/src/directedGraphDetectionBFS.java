//// dag applicable only on topo
//
//import java.util.ArrayList;
//import java.util.LinkedList;
//import java.util.*;
//
//public class directedGraphDetectionBFS {
//    public class boolean isCyclic(int V, ArrayList<ArrayList<Integer>> adj){
//        int[] indegree = new int[V];
//
//        // step-1: calc indegree of all nodes..
//        for (int i = 0; i < V; i++) {
//            for (int neighbour: adj.get(i)){
//                indegree[neighbour]++;
//            }
//        }
//
//        // add all 0 indigrees nodes to the queue
//        Queue<Integer> q = new LinkedList<>();
//        for (int i = 0; i < V; i++) {
//            if(indegree[i] == 0){
//                q.add(i);
//            }
//        }
//
//        // perform dfs
//        int count = 0;
//        while(!q.isEmpty()){
//            int node = q.poll();
//            count++;
//
//            for(int neighbour: adj.get(node)){
//                indegree[neighbour]--;
//                if (indegree[neighbour] == 0) {
//                    q.add(neighbour);
//                }
//            }
//        }
//        return count != V;
//    }
//
//}
