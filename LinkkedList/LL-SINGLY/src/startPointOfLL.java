//https://takeuforward.org/data-structure/starting-point-of-loop-in-a-linked-list/
//o(N) AND O(1)
import Imp.ListNode;


public class startPointOfLL {
    public ListNode detectCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while(fast!=null && fast.next != null){
            slow = slow.next;
            fast= fast.next.next;
            if(slow == fast){
                slow = head;
                while(slow!=fast){
                    slow = slow.next;
                    fast = fast.next;
                }
                return slow;
            }
        }
        return null;
    }
}
