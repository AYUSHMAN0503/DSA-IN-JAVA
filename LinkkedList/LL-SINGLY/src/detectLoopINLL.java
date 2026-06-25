import Imp.ListNode;

//https://leetcode.com/problems/linked-list-cycle/description/
//O(n)... and 0(1)
public class detectLoopINLL {
    public boolean hasCycle(ListNode head){
        ListNode slow = head;
        ListNode fast = head;
        while(fast!=null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                return true;
            }
        }
        return false;
    }
}
