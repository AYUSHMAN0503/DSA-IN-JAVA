//https://leetcode.com/problems/diameter-of-binary-tree/
import java.util.*;
import imp1.*;
//O(n)
// O(h) height space
//binary tree dp hi h ye
public class diameter {
    int maxD = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        dfs(root);
        return maxD;
    }
    int dfs(TreeNode node){
        if (node == null) return 0;
        int leftHeight = dfs(node.left);
        int rightHeight = dfs(node.right);
        maxD = Math.max(maxD, leftHeight+rightHeight);
        return 1 + Math.max( leftHeight, rightHeight);
    }

}
