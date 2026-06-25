import com.sun.source.tree.Tree;
import imp.*;
import java.util.*;

public class iterativePre {
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if(root == null) return result;

        Stack<TreeNode>stack = new Stack<>();
        stack.push(root);
         while(!stack.isEmpty()){
            TreeNode current= stack.pop();
            result.add(current.val);

            if(current.right != null) stack.push(current.right);// right push first so it comes laast
            if(current.left !=  null) stack.push(current.left);
         }
         return result;
    }
    public List<Integer> prac(TreeNode root){
        List<Integer> result = new ArrayList<>();
        if(root == null) return result;

        Stack<TreeNode> st = new Stack<>();
        st.add(root);
        while(!st.isEmpty()){
            TreeNode current = st.pop();
            result.add(current.val);

            if(current.right != null) st.push(current.right);
            if(current.left != null) st.push(current.left);
        }
        return result;
    }
}