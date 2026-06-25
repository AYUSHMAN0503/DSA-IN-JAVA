//https://leetcode.com/problems/balanced-binary-tree/
import java.util.*;
//Time: O(n), each node is visited once.
//
//Space: O(h), due to recursion stack (h = tree height).

import com.sun.source.tree.Tree;
import imp1.*;
public class heightBalanced {
    public boolean isBalanced(TreeNode root) {
        return checkheight(root)!= -1;
    }
    private int checkheight(TreeNode node){
        if(node == null) return 0;
        int leftHeight = checkheight(node.left);
        if(leftHeight == -1) return -1; // left subtree is not balanced
        int rightHeight = checkheight(node.right);
        if(rightHeight == -1) return -1; // rs is not balanced

        if(Math.abs(leftHeight - rightHeight)>1) return -1;
        return 1+ Math.max(leftHeight, rightHeight);
    }

}
