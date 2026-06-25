//https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/
import java.util.*;
import imp1.TreeNode;

class Pairr<K,V>{
    private K key;
    private V value;
    public Pairr(K key, V value){
        this.key = key;
        this.value = value;
    }
    public K getKey(){
        return key;
    }
    public V getValue(){
        return value;
    }
}

public class verticallOrder {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        Map<Integer,Map<Integer, PriorityQueue<Integer>>> nodes = new TreeMap<>();

        Queue<Pairr<TreeNode, Pairr<Integer,Integer>>> todo = new LinkedList<>();
        todo.add(new Pairr<>(root, new Pairr<>(0,0))); // node at (0,0)

        while(!todo.isEmpty()){
            Pairr<TreeNode, Pairr<Integer,Integer>> p = todo.poll();
            TreeNode node = p.getKey();
            int x = p.getValue().getKey(); // ye verical hai
            int y = p.getValue().getValue(); // ye level hai

            nodes.computeIfAbsent(x,k -> new TreeMap<>()).computeIfAbsent(y,k -> new PriorityQueue<>()).add(node.val);
            /*nodes is a TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>>
             x is the vertical line, y is the level
            You're ensuring that nodes[x][y] exists before inserting node.val */
            if(node.left != null){
                todo.add(new Pairr<>(node.left, new Pairr<>(x-1, y+1)));
            }
            if(node.right != null){
                todo.add(new Pairr<>(node.right, new Pairr<>(x+1,y+1)));
            }
        }
        List<List<Integer>>ans = new ArrayList<>();
        for(Map<Integer, PriorityQueue<Integer>> levelMap: nodes.values()){
            List<Integer> col = new ArrayList<>();
            for(PriorityQueue<Integer> pq: levelMap.values()){
                while(!pq.isEmpty()){
                    col.add(pq.poll());
                }
            }
            ans.add(col);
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