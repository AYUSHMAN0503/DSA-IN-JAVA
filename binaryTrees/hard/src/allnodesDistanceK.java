//https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree/
import imp2.TreeNode;
import java.util.*;

public class allnodesDistanceK {
    Map<TreeNode, TreeNode> parentMap = new HashMap<>();
    private void buildParentMap(TreeNode node, TreeNode parent){
        if(node == null) return;
        parentMap.put(node, parent);
        buildParentMap(node.left, node);
        buildParentMap(node.right, node);
    }
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k){
        List<Integer> res = new ArrayList<>();
        if(root == null) return res;

        // build parent pointers
        buildParentMap(root, null);
        //s2: bfs from target node
        Queue<TreeNode> queue = new LinkedList<>();
        Set<TreeNode> visited = new HashSet<>();
        queue.offer(target);
        visited.add(target);
        int currentLevel = 0;
        while(!queue.isEmpty()){
            int size = queue.size();
            if(currentLevel == k) break;
            currentLevel++;

            for(int i = 0; i<size; i++){
                TreeNode curr = queue.poll();
                //visit left child
                if(curr.left != null && !visited.contains(curr.left)){
                    queue.offer(curr.left);
                    visited.add(curr.left);
                }
                //visit right child
                if (curr.right != null && !visited.contains(curr.right)) {
                    queue.offer(curr.right);
                    visited.add(curr.right);
                }
                //visit parent
                TreeNode parent = parentMap.get(curr);
                if(parent!= null && !visited.contains(parent)){
                    queue.offer(parent);
                    visited.add(parent);
                }
            }
        }
        while(!queue.isEmpty()){
            res.add(queue.poll().val);
        }
        return res;
    }
}
