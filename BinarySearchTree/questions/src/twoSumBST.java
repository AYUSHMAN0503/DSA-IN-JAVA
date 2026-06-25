//https://leetcode.com/problems/two-sum-iv-input-is-a-bst/
import imp3.TreeNode;

import java.util.ArrayList;
import java.util.List;


public class twoSumBST {
    public boolean findTarget(TreeNode root, int k) {
        List<Integer> result = new ArrayList<>();
        inordertrav(root, result);
        int start = 0;
        int end = result.size()-1;
        while(start<end){
            int sum = result.get(start) + result.get(end);
            if(sum == k){
                return true;
            } else if(sum<k){
                start++;
            }else{
                end --;
            }
        }
        return false;
    }
    private void inordertrav(TreeNode node, List<Integer> result){
        if(node == null) return;
        inordertrav(node.left, result);
        result.add(node.val);
        inordertrav(node.right, result);
    }
}
