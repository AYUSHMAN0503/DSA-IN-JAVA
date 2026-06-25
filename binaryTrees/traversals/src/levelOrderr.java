//https://leetcode.com/problems/binary-tree-level-order-traversal/description/
/*Time Complexity: O(n)
Each node is visited exactly once.

Space Complexity: O(n)
In the worst case, the queue holds all nodes at the largest level (≈ n/2).

The result list holds all node values in level-grouped format.*/
import imp.TreeNode;
import java.util.*;

public class levelOrderr {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if(root == null) return result;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while(!queue.isEmpty()){
            int size = queue.size();
            List<Integer> level = new ArrayList<>();
            for (int i =0; i< size; i++){
                TreeNode current = queue.poll();
                level.add(current.val);
                if(current.left != null) queue.add(current.left);
                if(current.right != null) queue.add(current.right);
            }
            result.add(level);
        }

        return result;

    }
}
