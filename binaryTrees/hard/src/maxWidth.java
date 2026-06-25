//https://leetcode.com/problems/maximum-width-of-binary-tree/description/
import java.util.*;
import imp2.TreeNode;
// O(N) in both cases....
public class maxWidth {
    class Pair<K, V> {
        K key;
        V value;
        Pair(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }
    public int widthOfBinaryTree(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int maxWidth = 0;
        Queue<Pair<TreeNode, Integer>> q = new LinkedList<>();
        q.offer(new Pair<>(root, 0));
        while (!q.isEmpty()) {
            int size = q.size();
            int minIndex = q.peek().value;
            int first = 0;
            int last = 0;
            for (int i = 0; i < size; i++) {
                Pair<TreeNode, Integer> current = q.poll();
                TreeNode node = current.key;
                int index = current.value - minIndex;
                if (i == 0) {
                    first = index;
                }
                if (i == size - 1) {
                    last = index;
                }
                if (node.left != null) {
                    q.offer(new Pair<>(node.left, 2 * index + 1));
                }
                if (node.right != null) {
                    q.offer(new Pair<>(node.right, 2 * index + 2));
                }
            }
            maxWidth = Math.max(maxWidth, last - first + 1);
        }
        return maxWidth;
    }
}
