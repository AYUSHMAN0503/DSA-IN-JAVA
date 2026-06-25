import Imp.ListNode;

//    https://leetcode.com/problems/delete-node-in-a-linked-list/
public class delNodeInLL {
    public void deleteNode(ListNode node){
        node.val = node.next.val;
        node.next = node.next.next;
    }
}
