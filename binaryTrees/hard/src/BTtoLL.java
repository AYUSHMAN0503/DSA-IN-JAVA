//https://leetcode.com/problems/flatten-binary-tree-to-linked-list/description/
import java.util.*;
import imp2.TreeNode;

public class BTtoLL {
    public void flatten(TreeNode root) {
        TreeNode curr = root;
        while(curr != null){
            if(curr.left != null){
                TreeNode pred = curr.left;
                // finding rightmost of left subtree
                while(pred.right != null){
                    pred = pred.right;
                }
                pred.right = curr.right;
                // moving left subtree to right
                curr.right = curr.left;
                curr.left = null;
            }
            curr = curr.right;
        }
    }
}
