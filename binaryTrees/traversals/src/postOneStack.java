import imp.TreeNode;

import java.util.*;


/*1️⃣ Go left and push nodes
Keep moving to the left child and push each node into the stack until current becomes null.
2️⃣ Check the right subtree
Look at the node on top of the stack.
If it has a right child that hasn’t been processed, move to the right subtree.
Otherwise continue to step 3.
3️⃣ Process the node (root)
Pop the node from the stack, add it to the result, and mark it as last visited so we know its right subtree is already processed.*/
public class postOneStack {
    public List<Integer> postOrder(TreeNode root){
        List<Integer> result = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();

        TreeNode current = root;
        TreeNode lastVis = null;
        while(current != null || !stack.isEmpty()){
            //go to leftmost node
            while(current != null){
                stack.push(current);
                current = current.left;
            }
            TreeNode peekNode = stack.peek();

            // if right child exists and not processed yet
            if(peekNode.right != null && lastVis != peekNode.right){
                current = peekNode.right;
            } else {
                result.add(peekNode.val);
                lastVis = stack.pop();
            }
        }
        return result;
    }
}
