//https://leetcode.com/problems/binary-tree-postorder-traversal/description/

//O(N)
import imp.TreeNode;
import java.util.*;

public class postOrder {
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        postOrderTrav(root, result);
        return result;
    }
    private void postOrderTrav(TreeNode node, List<Integer> result){
        if(node == null) return;
        postOrderTrav(node.left, result);
        postOrderTrav(node.right, result);
        result.add(node.val);

    }

}

class Practice{
    static class TreeNode{
        public int val;
        TreeNode left;
        TreeNode right;

        TreeNode(){};
        TreeNode(int val){
            this.val = val;
        }
        TreeNode(int val, TreeNode left, TreeNode right){
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
    public List<Integer> post(TreeNode root){
        List<Integer> result = new ArrayList<>();
        postOrder(root, result);
        return result;
    }
    private void postOrder(TreeNode node, List<Integer> result){
        if(node == null) return;
        postOrder(node.left, result);
        postOrder(node.right, result);
        result.add(node.val);
    }
}
