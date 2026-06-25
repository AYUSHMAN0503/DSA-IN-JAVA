//https://leetcode.com/problems/maximum-depth-of-binary-tree/
import java.util.*;
import imp1.*;
//O(n)
public class heighgt {
    public int maxDepth(TreeNode root) {
        if(root == null) return 0;
        // recursively compute the depth of left and right subtees
        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);

        return 1+Math.max(leftDepth, rightDepth);
    }
}
