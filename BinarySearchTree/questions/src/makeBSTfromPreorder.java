//https://leetcode.com/problems/construct-binary-search-tree-from-preorder-traversal/

import java.util.*;
import imp3.TreeNode;

public class makeBSTfromPreorder {
    int index = 0;
    public TreeNode bstFromPreorder(int[] preorder) {
        return build(preorder, Integer.MAX_VALUE);
    }
    private TreeNode build(int[] preorder, int bound){
        if(index == preorder.length || preorder[index] > bound) {
            return null;
        }
        TreeNode root = new TreeNode(preorder[index++]);

        // left subtree
        root.left = build(preorder, root.val);
        root.right = build(preorder,bound);
        return root;
    }

}
