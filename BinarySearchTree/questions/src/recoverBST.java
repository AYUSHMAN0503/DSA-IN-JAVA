//https://leetcode.com/problems/recover-binary-search-tree/description/
import imp3.TreeNode;
/*| Variable | Purpose                            |
| -------- | ---------------------------------- |
| prev     | previously visited node in inorder |
| first    | first incorrect node               |
| second   | second incorrect node              |
*/
public class recoverBST {
    TreeNode first = null, prev =null, second = null;
    public void recoverTree(TreeNode root) {
        inordertrav(root);
        int temp = first.val;
        first.val = second.val;
        second.val = temp;
    }
    private void inordertrav(TreeNode node){
        if(node == null) return;
        inordertrav(node.left);

        // anomaly
        if(prev!=null && prev.val>node.val){
            if(first == null) first = prev; // first mistake..
            second = node; // second mistake, we keep on updating it. Because the first violation identifies the first wrong node, but the last violation identifies the second wrong node.
        }
        prev = node;
        inordertrav(node.right);
    }
}
/* morris trav
class Solution {
    public void recoverTree(TreeNode root) {
        TreeNode first = null, second = null, prev = null;
        TreeNode curr = root;

        while (curr != null) {
            if (curr.left == null) {
                if (prev != null && prev.val > curr.val) {
                    if (first == null) first = prev;
                    second = curr;
                }
                prev = curr;
                curr = curr.right;
            } else {
                TreeNode pre = curr.left;
                while (pre.right != null && pre.right != curr) {
                    pre = pre.right;
                }

                if (pre.right == null) {
                    pre.right = curr;
                    curr = curr.left;
                } else {
                    pre.right = null;

                    if (prev != null && prev.val > curr.val) {
                        if (first == null) first = prev;
                        second = curr;
                    }
                    prev = curr;
                    curr = curr.right;
                }
            }
        }
        // Swap the values
        int temp = first.val;
        first.val = second.val;
        second.val = temp;
    }
}

 */