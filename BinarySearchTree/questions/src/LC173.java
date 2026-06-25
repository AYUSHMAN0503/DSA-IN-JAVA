//https://leetcode.com/problems/binary-search-tree-iterator/
import imp3.TreeNode;

import java.util.Stack;

public class LC173 {
    private Stack<TreeNode> stack;
    public void BSTIterator(TreeNode root) {
        stack = new Stack<>();
        pushLeft(root);
    }
    private void pushLeft(TreeNode node){
        while(node != null){
            stack.push(node);
            node = node.left;
        }
    }

    public int next() {
        TreeNode node = stack.pop();
        if(node.right != null){
            pushLeft(node.right);
        }
        return node.val;
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }
}
