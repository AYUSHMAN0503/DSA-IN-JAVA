//https://www.geeksforgeeks.org/problems/top-view-of-binary-tree/1

import java.util.*;
class Node{
    int data;
    Node left;
    Node right;
    Node(int data){
        this.data = data;
        left=null;
        right=null;
    }
}


class topView {
    static class Pair<U, V> {
        public final U first;
        public final V second;

        public Pair(U first, V second) {
            this.first = first;
            this.second = second;
        }
    }

    static ArrayList<Integer> topVieww(Node root) {
        ArrayList<Integer> result = new ArrayList<>();
        if(root == null) return result;

        Map<Integer, Integer> ma = new TreeMap<>();
        Queue<Pair<Node, Integer>> q = new LinkedList<>();

        q.add(new Pair<>(root, 0));
        // bfs
         while(!q.isEmpty()){
             Pair<Node,Integer> pair = q.poll();
             Node node = pair.first;
             int line = pair.second;
                // If the vertical position is not already
             //  in the map, add the node's data to the map
             if(!ma.containsKey(line)){
                 ma.put(line, node.data);
             }
             if(node.left != null){
                 q.add(new Pair<>(node.left, line -1));
             }
             if(node.right != null){
                 q.add(new Pair<>(node.right, line + 1));
             }
         }
         for(int value : ma.values()){
             result.add(value);
         }
         return result;
    }
}