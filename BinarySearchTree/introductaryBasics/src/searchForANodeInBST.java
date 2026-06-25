import com.sun.source.tree.Tree;

import java.awt.event.TextEvent;

class TreeNode{
    int val;
    TreeNode left, right;
    TreeNode(int x){
        val =x;
    }
}

public class searchForANodeInBST {
    public TreeNode searchBST(TreeNode root, int key){
        if(root == null || root.val == key){
            return root;
        }
        if(key< root.val){
            return searchBST(root.left, key);
        }
        return searchBST(root.right, key);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(8);
        root.left = new TreeNode(3);
        root.right = new TreeNode(10);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(6);
        root.right.right = new TreeNode(14);

        searchForANodeInBST sol = new searchForANodeInBST();
        int key = 120;
        TreeNode result = sol.searchBST(root,key);
        System.out.println(result.val);
    }
}
