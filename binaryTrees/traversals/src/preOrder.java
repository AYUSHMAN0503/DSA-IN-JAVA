//https://leetcode.com/problems/binary-tree-preorder-traversal/

import imp.TreeNode;
import java.util.*;
//O(n) complexity
public class preOrder {
    public List<Integer> preOrderTraversal(TreeNode root){
        List<Integer> result = new ArrayList<>();
        preOrder(root, result);
        return result;

    }
    private void preOrder(TreeNode node, List<Integer> result){
        if(node == null) return;
        result.add(node.val); // visit node
        preOrder(node.left, result); // left
        preOrder(node.right, result); // right
    }

}
 class Practicee{
    static class TreeNode{
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(){}
        TreeNode(int val){
            this.val = val;
        }
        TreeNode(int val, TreeNode left, TreeNode right){
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
    public List<Integer> preOrder(TreeNode root){
        List<Integer> result = new ArrayList<>();
        preOrderTrav(root, result);
        return result;
    }
    public void preOrderTrav(TreeNode node, List<Integer> result){
        if(node == null) return;
        result.add(node.val);
        preOrderTrav(node.left,result);
        preOrderTrav(node.right,result);

    }
}