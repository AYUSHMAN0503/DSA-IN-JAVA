//https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/description/

import java.util.*;
import com.sun.source.tree.Tree;
import imp1.*;

public class zigZag {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if(root == null) return result;
        /*We initialize a queue (FIFO) to perform a level-order traversal.
            We start by adding the root node to the queue.
        */

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        boolean leftToRight = true;

        while(!queue.isEmpty()){
            int size = queue.size(); //size stores how many nodes are on the current level.

            LinkedList<Integer> level = new LinkedList<>();
                //We use LinkedList so we can efficiently do addFirst() and addLast() depending on direction.
            for (int i = 0; i < size; i++) {
                TreeNode current = queue.poll();
                /*Loop through all nodes on the current level.

                poll() takes out the front node from the queue to process.*/
                if(leftToRight){
                    level.addLast(current.val);
                } else {
                    level.addFirst(current.val);
                }
                /*If direction is left-to-right → add node’s value to the end of the list.

                If direction is right-to-left → add node’s value to the start of the list.*/
                if(current.left != null) queue.offer(current.left);
                if(current.right != null) queue.offer(current.right);
                //Classic BFS — we enqueue the left and right children (if they exist), regardless of direction.
                //⚠️ Important: Enqueue order remains left-to-right always.
                //We don’t change how we traverse the tree — we only change how we display the values.
            }
            result.add(level);
            leftToRight = !leftToRight;
            /*Add the processed level list to the final result.
            Flip the direction flag so the next level is reversed.*/
        }
        return result;
    }

}
