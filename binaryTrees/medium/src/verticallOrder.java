//https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/
import java.util.*;
import imp1.TreeNode;

public class verticallOrder {
    class Pair{
        TreeNode node; int vertical; int level;
        Pair(TreeNode node, int vertical, int level){
            this.node = node;
            this.vertical = vertical;
            this.level = level;
        }
    }
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        Map<Integer, Map<Integer, PriorityQueue<Integer>>> nodes = new TreeMap<>();
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(root, 0,0));
        while(!q.isEmpty()){
            Pair curr = q.poll();
            TreeNode node = curr.node;
            int vertical = curr.vertical;
            int level = curr.level;

            //create verical map if it doesn't exist
            if(!nodes.containsKey(vertical)){
                nodes.put(vertical, new TreeMap<>());
            }
            // create pq if level doesn't exist
            if(!nodes.get(vertical).containsKey(level)){
                nodes.get(vertical).put(level, new PriorityQueue<>());
            }
            //add value
            nodes.get(vertical).get(level).offer(node.val);
            //left child
            if(node.left != null){
                q.offer(new Pair(node.left, vertical-1, level+1));
            }
            //right child
            if(node.right!= null){
                q.offer(new Pair(node.right, vertical+1,level+1));
            }
        }
        List<List<Integer>> ans = new ArrayList<>();
        for(Map<Integer, PriorityQueue<Integer>> levelMap: nodes.values()){
            List<Integer> column = new ArrayList<>();
            for(PriorityQueue<Integer> pq : levelMap.values()){
                while (!pq.isEmpty()){
                    column.add(pq.poll());
                }
            }
            ans.add(column);
        }
        return ans;
    }
}

/*| Step                          | Cost               |
| ----------------------------- | ------------------ |
| BFS traversal + PQ insertions | `O(n log k)`       |
| TreeMap insertions            | `O(n log n)`       |
| PQ polling (in result loop)   | `O(n log k)`       |
| **Total**                     | **`O(n log n)`** ✅ |

space = O(n) */