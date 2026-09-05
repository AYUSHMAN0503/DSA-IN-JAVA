//https://leetcode.com/problems/maximum-sum-bst-in-binary-tree/
import imp3.TreeNode;

public class maxSumBST {
    class NodeValue{
        int minNode;
        int maxNode;
        int sum;
        NodeValue(int minNode, int maxNode, int sum){
            this.minNode = minNode;
            this.maxNode = maxNode;
            this.sum = sum;
        }
    }
    int ans = 0;
    public int maxSumBST(TreeNode root){
        dfs(root);
        return ans;
    }
    private NodeValue dfs(TreeNode root){
        if(root == null){
            return new NodeValue(Integer.MAX_VALUE, Integer.MIN_VALUE, 0);
        }
        NodeValue left = dfs(root.left);
        NodeValue right = dfs(root.right);
        if(left.maxNode<root.val && root.val<right.minNode){
            int currSum = left.sum+right.sum+root.val;
            ans = Math.max(ans,currSum);
            return new NodeValue( //sends info to the parent, flows upward
                    Math.min(root.val, left.minNode),
                    Math.max(root.val, right.maxNode),
                    currSum);
        }
        //invalid BST
        return new NodeValue(Integer.MIN_VALUE, Integer.MAX_VALUE,0);
    }

}
