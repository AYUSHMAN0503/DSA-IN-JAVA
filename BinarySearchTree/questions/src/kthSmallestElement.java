//https://leetcode.com/problems/kth-smallest-element-in-a-bst/description/
import java.util.*;
import imp3.TreeNode;
// inorder traverse karde isme jo usme sabse k hoga vahi answer hai
//logic : because in BST inorder gives the answer sorted
public class kthSmallestElement {
    int count = 0;
    int result = -1;
    public int kthSmallest(TreeNode root, int k) {
        inorder(root, k);
        return result;
    }
    private void inorder(TreeNode node, int k){
        if(node == null || count >= k) return;

        //left subtree
        inorder(node.left, k);

        count++;
        if(count == k){
            result = node.val;
            return;
        }
        //right subtree
         inorder(node.right, k);
    }
}
