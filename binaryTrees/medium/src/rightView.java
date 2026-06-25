//https://leetcode.com/problems/binary-tree-right-side-view/description/
import com.sun.source.tree.Tree;
import imp1.*;
import java.util.*;

public class rightView {
    public List<Integer> rightSideView(TreeNode root){
        List<Integer> result = new ArrayList<>();
        dfs(root, 0,result);
        return result;
    }
    private void dfs(TreeNode node, int level, List<Integer> result){
        if(node == null) return;
        if(level == result.size()){ /* What does result.size() represent?
            It tells you how many levels have been "filled" in the answer list so far*/
            result.add(node.val);
        }
        //right
        dfs(node.right, level+1, result);
        /*Because our rule is:
            if(level == result.size())
            we only record the first node we see at that level.
            Since we explore right side first, the first node is always the rightmost node.*/
        dfs(node.left, level+1, result); // we visit left becuasse we still have to traverse the tree fully and left may contain deeper nodes
    }


}
