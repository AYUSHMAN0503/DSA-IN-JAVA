import java.util.*;

public class predecessorSuccessor {
    class Node {
        int data;
        Node left, right;
        Node(int x) {
            data = x;
            left = right = null;
        }
    }
    public ArrayList<Node> findPreSuc(Node root, int key){
        ArrayList<Node> res = new ArrayList<>();
        Node pre = null; //predecessor
        Node suc = null; //successor
        Node curr = root;
        while(curr != null){
            if(curr.data<key){
                pre = curr;
                curr = curr.right;
            }
            else if (curr.data>key){
                suc = curr;
                curr = curr.left;
            } else {
                //predecessor = max of left subtree
                if(curr.left != null){
                    Node temp = curr.left;
                    while(temp.right!= null){
                        temp = temp.right;
                    }
                    pre = temp;
                }
                // successor = min of right subtree

                if(curr.right!= null){
                    Node temp = curr.right;
                    while(temp.left != null){
                        temp = temp.left;
                    }
                    suc = temp;
                }
                break;
            }
        }
        res.add(pre);
        res.add(suc);
        return res;
    }
}
