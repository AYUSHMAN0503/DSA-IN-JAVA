//https://leetcode.com/problems/count-complete-tree-nodes/submissions/1706466939/

import java.util.*;
import imp2.TreeNode;
/*In a perfect binary tree:
Total nodes = 2^height - 1
*/

/*| Metric        | Value     |
| ------------- | --------- |
| Time          | O(log² N) |
| Space (stack) | O(log N)  |
*/
/* Why log² N?
Each recursive call takes O(log N) (to compute heights)

There are O(log N) levels in the tree*/

public class countNodesCompleteTRee {
    public int countNodes(TreeNode root){
        if(root == null) return 0;
        int lh = getLeftHeight(root);
        int rh = getRightHeight(root);

        if(lh == rh){
            return (int)Math.pow(2, lh) -1;
        } else { /* It means: "This tree is NOT perfect."
            So we can’t use the shortcut formula 2^h - 1.
            Instead, we just go down both left and right subtrees, and count manually. */
            return 1+countNodes(root.left) + countNodes(root.right);
        }
    }
    private int getLeftHeight(TreeNode node){
        int height = 0;
         while(node != null){
             height++;
             node = node.left;
         }
         return height;
    }
    private int getRightHeight(TreeNode node){
        int height = 0;
        while(node != null){
            height++;
            node = node.right;
        }
        return height;
    }

}
