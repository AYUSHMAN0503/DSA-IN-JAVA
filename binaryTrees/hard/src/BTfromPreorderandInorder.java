//https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/

//O(n) in both cases..
import java.util.*;

import com.sun.source.tree.Tree;
import imp2.TreeNode;

public class BTfromPreorderandInorder {
    private int preIndex = 0; // tracks current poisition in preorder..
    private Map<Integer, Integer> inOrderIndexMap = new HashMap<>();

    public TreeNode buildTree(int[] preorder, int[] inorder){
        for(int i =0; i<inorder.length; i++){
            inOrderIndexMap.put(inorder[i], i); //We're populating the inorderIndexMap with each value's index.
        }
        return builder(preorder, 0, inorder.length-1);
    }

    private TreeNode builder(int[] preorder, int inStart, int inEnd){
        if(inStart>inEnd) return null;

        //pick current root from preorder
        int rootVal = preorder[preIndex++];
        TreeNode root = new TreeNode(rootVal);

        //get root's index in inorder
        int inIndex = inOrderIndexMap.get(rootVal);

        root.left = builder(preorder, inStart, inIndex-1);
        root.right = builder(preorder, inIndex+1, inEnd);
        return root;
    }

}
