import Imp.ListNode;

//https://leetcode.com/problems/middle-of-the-linked-list/description/
//O(n)
public class midOfLL {
    public ListNode middleNode(ListNode head){
        if(head == null){
            return null;
        }
        ListNode slow = head;
        ListNode fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
}
