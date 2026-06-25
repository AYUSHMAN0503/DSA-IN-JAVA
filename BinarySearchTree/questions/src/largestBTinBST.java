// https://www.geeksforgeeks.org/problems/largest-bst/1

class NodeValue {
    public int minNode, maxNode, maxSize;

    NodeValue(int minNode, int maxNode, int maxSize) {
        this.minNode = minNode;
        this.maxNode = maxNode;
        this.maxSize = maxSize;
    }
}

public class largestBTinBST {

    // Tree Node class
    static class Node {
        int data;
        Node left, right;
        public Node(int d) {
            data = d;
            left = right = null;
        }
    }

    private static NodeValue dfs(Node root) {
        // Base case: empty subtree is a valid BST of size 0
        if (root == null) {
            return new NodeValue(Integer.MAX_VALUE, Integer.MIN_VALUE, 0);
        }

        NodeValue left = dfs(root.left);
        NodeValue right = dfs(root.right);

        // Check if current subtree is a BST
        if (left.maxNode < root.data && root.data < right.minNode) {
            int minVal = Math.min(root.data, left.minNode);
            int maxVal = Math.max(root.data, right.maxNode);
            int totalSize = left.maxSize + right.maxSize + 1;

            return new NodeValue(minVal, maxVal, totalSize);
        }

        // If not BST, return max BST size seen in left or right
        return new NodeValue(Integer.MIN_VALUE, Integer.MAX_VALUE, Math.max(left.maxSize, right.maxSize));
    }

    public static int largestBst(Node root) {
        return dfs(root).maxSize;
    }
}
