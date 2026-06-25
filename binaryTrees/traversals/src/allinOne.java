
import imp.TreeNode;
import java.util.*;

public class allinOne {
    class Pair {
        TreeNode node;
        int num;

        Pair(TreeNode node, int num) {
            this.node = node;
            this.num = num;
        }
    }

    public void allTraversals(TreeNode root){
        List<Integer> preorder = new ArrayList<>();
        List<Integer> inorder = new ArrayList<>();
        List<Integer> postorder = new ArrayList<>();

        if(root == null) return;
        //node, state
        Stack<Pair> stack = new Stack<>();
        stack.push(new Pair(root, 1));

        while(!stack.isEmpty()){
            Pair top = stack.pop();
            if (top.num == 1) {
                // PREORDER
                preorder.add(top.node.val);
                top.num++;
                stack.push(top); // push back with incremented state

                if (top.node.left != null) {
                    stack.push(new Pair(top.node.left, 1));
                }

            } else if (top.num == 2) {
                // INORDER
                inorder.add(top.node.val);
                top.num++;
                stack.push(top);

                if (top.node.right != null) {
                    stack.push(new Pair(top.node.right, 1));
                }

            } else {
                // POSTORDER
                postorder.add(top.node.val);
            }
        }
    }
}
