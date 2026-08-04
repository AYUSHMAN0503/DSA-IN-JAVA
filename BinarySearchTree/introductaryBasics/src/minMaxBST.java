import com.sun.source.tree.Tree;


public class minMaxBST {
    class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int value) {
            val = value;
            left = right = null;
        }
    }
    public static int findMin(TreeNode root){
        if(root == null) throw new IllegalArgumentException("Tree is empty");

        TreeNode curr = root;
        while(curr.left != null){
            curr = curr.left;
        }
        return curr.val;
    }
    public static int findMax(TreeNode root){
        if(root == null) return 0;
        TreeNode curr =root;
        while(curr.right != null){
            curr = curr.right;
        }
         return curr.val;

    }
}

