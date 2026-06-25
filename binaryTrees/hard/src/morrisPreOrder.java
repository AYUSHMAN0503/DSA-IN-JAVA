//https://leetcode.com/problems/binary-tree-preorder-traversal/
import java.util.*;
import imp2.TreeNode;


public class morrisPreOrder {
    List<Integer> preorderTraverse(TreeNode root, List<Integer> list) {
        List<Integer> preOrder = new ArrayList<>();

        TreeNode curr = root;
        while(curr != null){
            if(curr.left == null) {
                preOrder.add(curr.val);
                curr= curr.right;
            } else{
                TreeNode prev = curr.left;
                while(prev.right != null && prev.right!=curr){
                    prev = prev.right;
                }
                if(prev.right == null){
                    prev.right = curr;
                    curr = curr.left;
                } else{
                    // If the right child of the
                    // rightmost node is not null
                    // Reset the right child to null
                    prev.right = null;

                    // Add the value of the
                    // current node to the preorder list
                    preOrder.add(curr.val);

                    // Move to the right child
                    curr = curr.right;
                }
            }
        }
        return preOrder;
    }
}