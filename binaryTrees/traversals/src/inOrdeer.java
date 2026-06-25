//https://leetcode.com/problems/binary-tree-inorder-traversal/submissions/1692902288/
//O(N)
import imp.TreeNode;
import java.util.*;

public class inOrdeer {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        inordertrav(root, result);
        return result;
    }

    private void inordertrav(TreeNode node, List<Integer> result) {
        if(node == null) return;
        inordertrav(node.left, result);//left
        result.add(node.val); // root
        inordertrav(node.right, result); // right

    }
}
class practice{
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
    public List<Integer> inorder(TreeNode root){
        List<Integer> result = new ArrayList<>();
        inorderTrav(root, result);
        return result;
    }
    private void inorderTrav(TreeNode node, List<Integer> result){
        if(node == null) return;
        inorderTrav(node.left, result); //left
        result.add(node.val); // root
        inorderTrav(node.right, result); //right
    }
}