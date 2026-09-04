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
    static class Pair {
        public final Node first;
        public final int second;
        public Pair(Node first, int second) {
            this.first = first;
            this.second = second;
        }
    }

    static ArrayList<Integer> topVieww(Node root) {
        ArrayList<Integer> result = new ArrayList<>();
        if(root == null) return result;
        Queue<Pair> q = new LinkedList<>();
        Map<Integer, Integer> map = new TreeMap<>();
        q.add(new Pair(root, 0));

        while(!q.isEmpty()){
            Pair pair = q.poll();
            Node node =  pair.first;
            int line = pair.second;
            if(!map.containsKey(line)){
                map.put(line, node.data);
            }
            if(node.left != null){
                q.add(new Pair(node.left, line-1));
            }
            if(node.right != null){
                q.add(new Pair(node.right, line +1));
            }
        }
        for(int value: map.values()){
            result.add(value);
        }
        return result;
    }
}