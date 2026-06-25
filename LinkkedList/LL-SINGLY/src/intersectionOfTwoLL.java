//https://leetcode.com/problems/intersection-of-two-linked-lists/description/

//But remember — intersection means they share the exact same node in memory, not just the same value.
//o(N+M) AND o(1)..

import Imp.ListNode;

public class intersectionOfTwoLL {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {

        // Step 1: Create two pointers, one for each list
        ListNode a = headA;
        ListNode b = headB;

        // Step 2: Move both pointers step by step
        // If either reaches the end of its list, jump to the head of the other
        // This syncs them so they meet at the intersection if one exists
        while (a != b) {
            // If pointer 'a' reaches the end of List A, jump to List B's head
            if (a == null) {
                a = headB;
            } else {
                a = a.next;
            }

            // If pointer 'b' reaches the end of List B, jump to List A's head
            if (b == null) {
                b = headA;
            } else {
                b = b.next;
            }
        }

        // Step 3: Either both pointers are at the intersection node,
        // or they are both null (no intersection)
        return a;
    }
}
