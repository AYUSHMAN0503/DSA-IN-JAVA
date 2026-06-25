//https://leetcode.com/problems/binary-tree-maximum-path-sum/
import java.util.*;

import com.sun.source.tree.Tree;
import imp1.*;

public class pathSumMaximum {
    int maxSum = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        dfs(root);
        return maxSum;

    }
    int dfs(TreeNode node){
        if (node == null) return 0;
        int maxLeft = dfs(node.left);
        int maxRight = dfs(node.right);

        int localPath = node.val + Math.max(0, maxLeft)+ Math.max(0,maxRight);
        maxSum = Math.max(maxSum, localPath);
        return node.val + Math.max(0, Math.max(maxLeft, maxRight)); //The return line gives the parent the best single downward path starting from this node.
    }
}
