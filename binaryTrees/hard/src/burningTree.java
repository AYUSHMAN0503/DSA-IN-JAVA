//https://www.geeksforgeeks.org/problems/burning-tree/1
import java.util.*;
import imp2.Node;
class burningTree {
    Map<Node, Node> parentMap = new HashMap<>();
    private Node buildParentMap(Node node, Node parent, int target) {
        if (node == null) {
            return null;
        }
        parentMap.put(node, parent);
        if (node.data == target) {
            return node;
        }
        Node left = buildParentMap(node.left, node, target);
        if (left != null) {
            return left;
        }
        return buildParentMap(node.right, node, target);
    }

    public int minTime(Node root, int target) {
        if (root == null) {
            return 0;
        }
        // find target node while building parent map
        Node targetNode = buildParentMap(root, null, target);
        Queue<Node> queue = new LinkedList<>();
        Set<Node> visited = new HashSet<>();
        queue.offer(targetNode);
        visited.add(targetNode);
        int burnTime = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            boolean burnedNewNode = false;
            for (int i = 0; i < size; i++) {
                Node curr = queue.poll();
                if (curr.left != null && !visited.contains(curr.left)) {
                    burnedNewNode = true;
                    queue.offer(curr.left);
                    visited.add(curr.left);
                }
                if (curr.right != null && !visited.contains(curr.right)) {
                    burnedNewNode = true;
                    queue.offer(curr.right);
                    visited.add(curr.right);
                }
                // helps us go up for burning!!
                Node parent = parentMap.get(curr);
                if (parent != null && !visited.contains(parent)) {
                    burnedNewNode = true;
                    queue.offer(parent);
                    visited.add(parent);
                }
            }
            // increase time only if fire spread further
            if (burnedNewNode) {
                burnTime++;
            }
        }
        return burnTime;
    }
}