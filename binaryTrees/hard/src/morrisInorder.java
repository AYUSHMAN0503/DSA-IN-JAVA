import java.util.*;
import imp2.TreeNode;

public class morrisInorder {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> inorder = new ArrayList<>();

        TreeNode curr = root;
        while(curr != null){
            if (curr.left == null){
                inorder.add(curr.val);
                curr = curr.right;
            } else {
                TreeNode pred  = curr.left;
                while (pred.right != null && pred.right != curr) {
                    pred = pred.right;
                }

                if (pred.right == null) {
                    // Make thread (temporary link)
                    pred.right = curr;
                    curr = curr.left;
                } else {
                    // Thread already exists → left subtree done
                    pred.right = null;
                    inorder.add(curr.val);
                    curr = curr.right;
                }
            }
        }
        return inorder;
    }
}