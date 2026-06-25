import java.util.ArrayList;
import java.util.*;
import imp.TreeNode;
public class iterativeIn {
    public List<Integer> inordertraversal(TreeNode root){
        List<Integer> result = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();
        TreeNode current = root;

        while(current != null || !stack.isEmpty()){
            // push all left nodes
            while(current!= null){
                stack.push(current);
                current = current.left;
            }
            // proces
             current = stack.pop();
            result.add(current.val);
            // right
            current = current.right;
        }
        return result;
    }

}
