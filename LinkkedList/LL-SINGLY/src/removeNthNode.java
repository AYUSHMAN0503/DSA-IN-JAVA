//https://leetcode.com/problems/remove-nth-node-from-end-of-list/
import Imp.ListNode;

import java.util.List;

public class removeNthNode {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        // crate node to handle edge cases like deleting head..
        ListNode dummy = new ListNode(0,head);
        ListNode first = dummy;
        ListNode second = dummy;
        // step 2 : advance first 'n+1' steps
        for (int i = 0; i <=n; i++) {
            first = first.next;
        }
        // move both until first hits end..
        while(first!=null){
            first = first.next;
            second = second.next;
        }
        //delete
        second.next = second.next.next;
        return dummy.next;//This gives you the actual start of the new list, even if the original head was removed or changed.

    }
}
