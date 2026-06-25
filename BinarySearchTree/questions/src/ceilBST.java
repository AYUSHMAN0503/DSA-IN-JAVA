//https://www.geeksforgeeks.org/problems/implementing-ceil-in-bst/1

public class ceilBST {
    class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            left = right = null;
        }
    }
    int findCeil(Node root, int key) {
        int ceil = -1;
        while(root != null){
            if(root.data == key) {
                return key;
            } else if(root.data<key){
                root = root.right;
                /* if you're currently at a node with root.data < key, then:
                That node cannot be the ceil, because it's less than the key.
                And since all nodes in its left subtree are even smaller, no point going left.
                Hence, we ignore it and go right — hoping to find a larger or equal value.
                 */
            }else {
                ceil = root.data;
                root = root.left;
            }
        }
        return ceil;
    }
}
