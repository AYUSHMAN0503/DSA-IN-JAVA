//https://www.geeksforgeeks.org/problems/children-sum-parent/1
import java.util.*;

import imp2.Node;
//O(n) both cases..
public class childSum {
    public static int isSumProperty(Node root) {
        if(root == null || (root.left == null && root.right == null)) return 1;
        int sum = 0;
        if(root.left!= null){
            sum += root.left.data;
        }
        if(root.right != null){
            sum+= root.right.data;
        }

        if((root.data == sum ) && (isSumProperty(root.left) == 1) && (isSumProperty(root.right) == 1)){
            return 1;
        } else return 0;
    }
}
