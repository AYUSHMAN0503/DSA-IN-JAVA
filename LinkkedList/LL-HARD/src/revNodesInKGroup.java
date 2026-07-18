//https://leetcode.com/problems/reverse-nodes-in-k-group/description/
import Imp.ListNode;
// https://leetcode.com/problems/reverse-nodes-in-k-group/description/

import Imp.ListNode;

public class revNodesInKGroup {
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k == 1) {
            return head;
        }
        // Original List:
        // 1 -> 2 -> 3 -> 4 -> 5 -> 6, k = 3
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        // Initially:
        // dummy
        //   |
        //   v
        // 0 -> 1 -> 2 -> 3 -> 4 -> 5 -> 6
        // groupPrev always points to the node BEFORE the group
        ListNode groupPrev = dummy;
        while (true) {
            ListNode kth = getKthNode(groupPrev, k);
            // First iteration:
            // groupPrev = dummy
            // 0 -> 1 -> 2 -> 3 -> 4 -> 5 -> 6
            // ^
            // groupPrev
            // Move 3 nodes:
            // 0 -> 1 (1st)
            //      -> 2 (2nd)
            //      -> 3 (3rd)
            // kth = node 3
            if (kth == null)
                break; // Less than k nodes remain
            ListNode groupNext = kth.next;
            // kth = 3
            // 1 -> 2 -> 3 -> 4 -> 5 -> 6
            //           ^
            //          kth
            //
            // groupNext = 4
            // 4 is NOT reversed.
            // It marks where we stop reversing.
            ListNode prev = groupNext;
            // prev = 4
            // We DON'T initialize prev = null.We initialize it to groupNext so that after reversal:
            // 3 -> 2 -> 1 -> 4
            // instead of
            // 3 -> 2 -> 1 -> null
            ListNode curr = groupPrev.next;
            // curr = 1
            // Current situation:
            // prev = 4
            // curr
            //  |
            //  v
            // 1 -> 2 -> 3 -> 4 -> 5 -> 6
            while (curr != groupNext) {
                // -------- First Iteration --------
                // temp = 2
                // 1 -> 2 -> 3 -> 4
                // curr.next = prev
                // 1 -> 4
                // prev = 1
                // curr = 2
                // -------- Second Iteration -------
                // temp = 3
                // 2 -> 1 -> 4
                // prev = 2
                // curr = 3
                // -------- Third Iteration --------
                // temp = 4
                // 3 -> 2 -> 1 -> 4
                // prev = 3
                // curr = 4
                // Now curr == groupNext
                // Loop stops.
                ListNode temp = curr.next;
                curr.next = prev;
                prev = curr;
                curr = temp;
            }
            // At this point we have internally:
            // 3 -> 2 -> 1 -> 4 -> 5 -> 6
            // BUT dummy is still pointing to 1:
            // 0 -> 1
            ListNode temp = groupPrev.next;
            // groupPrev.next = 1
            // temp stores 1 because
            // after reversal 1 becomes the tail.
            // temp = 1
            groupPrev.next = kth;
            // Connect previous part to reversed group.
            // Before: 0 -> 1
            // After:0 -> 3 -> 2 -> 1 -> 4 -> 5 -> 6
            groupPrev = temp;
            // groupPrev = 1
            // Current list:
            // 0 -> 3 -> 2 -> 1 -> 4 -> 5 -> 6
            //                ^
            //           groupPrev
            // Next group starts after node 1.
        }
        return dummy.next;
    }

    private ListNode getKthNode(ListNode start, int k) {
        while (start != null && k > 0) {
            start = start.next;
            k--;
        }
        return start;
        // start = dummy
        // 0 -> 1 -> 2 -> 3 -> 4, k = 3
        // Move:
        // start = 1
        // start = 2
        // start = 3
        // Return node 3.
        // If we cannot move k steps,return null.

    }
}