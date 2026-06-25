////https://www.geeksforgeeks.org/problems/boundary-traversal-of-binary-tree/1
//
////O(n) and O(n) in both cases.......
//import java.util.*;
//class Node {
//    int data;
//    Node left, right;
//
//    public Node(int d)
//    {
//        data = d;
//        left = right = null;
//    }
//}
//
//public class boundaryTrav {
//    ArrayList<Integer> boundaryTraversal(Node node) {
//        ArrayList<Integer> result = new ArrayList<>();
//        if(node == null) return result;
//        if(!isLeaf(node)) result.add(node.data); // root only if not a leaf
//
//        addLeftboundary(node, result);
//        addLeaves(node, result);
//        addRightboundary(node,result);
//
//        return result;
//    }
//}
