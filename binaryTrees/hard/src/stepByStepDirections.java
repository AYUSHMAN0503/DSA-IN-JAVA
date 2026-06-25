//https://leetcode.com/problems/step-by-step-directions-from-a-binary-tree-node-to-another/

import imp2.TreeNode;
class Solution {
    public String getDirections(TreeNode root, int startValue, int destValue) {
        StringBuilder startPath = new StringBuilder();
        StringBuilder destPath = new StringBuilder();
        findPath(root, startValue, startPath);
        findPath(root, destValue, destPath);

        int i = 0;
        while(i< startPath.length() && i<destPath.length() && startPath.charAt(i) == destPath.charAt(i)){
            i++;
        }
        StringBuilder ans = new StringBuilder();
        for(int j = i; j<startPath.length(); j++){
            ans.append('U');
        }
        ans.append(destPath.substring(i));
        return ans.toString();
    }
    private boolean findPath(TreeNode node, int target, StringBuilder path){
        if(node == null){
            return false;
        }
        if(node.val == target){
            return true;
        }
        path.append('L');
        if(findPath(node.left, target, path)){
            return true;
        }
        path.deleteCharAt(path.length() - 1);
        path.append('R');
        if(findPath(node.right, target, path)){
            return true;
        }
        path.deleteCharAt(path.length()-1);
        return false;

    }
}
/*
INTUITION:
We first find:
1. path from root -> start node
2. path from root -> destination node

Example:
root -> start = "RL"
root -> dest  = "RR"
Common prefix:
"R"
This common part represents:
root -> LCA
After removing common prefix:
start remaining = "L"
dest remaining  = "R"
To move from start -> LCA:
replace remaining start path with 'U'
"L" -> "U"
Then append remaining destination path.

Final:
"U" + "R" = "UR"
--------------------------------------------------

findPath(node, target, path):
Purpose: Find path from current node -> target node.
Returns:
true  -> target found in this subtree
false -> target not found

How it works:
1. Try going LEFT
   append 'L'
2. If target found in left subtree:
   keep the path and return true
3. Otherwise backtrack:
   remove last character
4. Try RIGHT
   append 'R'
5. If found:
   return true
6. Otherwise backtrack again

Backtracking is important because:
wrong directions must be removed from path.
--------------------------------------------------

getDirections():
1. Find root -> start path
2. Find root -> dest path
3. Remove common prefix
   (this shared part is root -> LCA)
4. Remaining part in start path:
   convert each character into 'U'
5. Append remaining destination path
6. Return final answer


Time Complexity: O(N)
Space Complexity: O(H)
*/