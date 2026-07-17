//https://leetcode.com/problems/sort-list/description/
//O(n log n)
import Imp.ListNode;

import java.util.List;

public class sortLINKLIST {
    public ListNode sortList(ListNode head){
        if(head == null || head.next == null){
            return head;
        }
        // split into two halves
        ListNode mid = getMid(head);
        ListNode left = head;
        ListNode right = mid;
        
        // step 2: recursively sort both halves
        left = sortList(left);
        right = sortList(right);
        // step 3: merge the sorted halves..
        return merge(left, right);
    }

    private ListNode merge(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode();
        ListNode tail = dummy;

        while (l1 != null && l2 != null) {
            if (l1.val < l2.val) {
                tail.next = l1;
                l1 = l1.next;
            } else {
                tail.next = l2;
                l2 = l2.next;
            }
            tail = tail.next;
        }
        // this means one list is over, the other one remains a bit
        if(l1!= null ){
            tail.next = l1;
        } else{
            tail.next = l2;
        }
        return dummy.next;
    }

    private ListNode getMid(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        ListNode prev = null;
        while(fast!= null && fast.next!= null){
            prev =slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        if(prev!=null){
            prev.next = null; // break the list into two parts..
        }
        return slow; // mid pe h ue
    }
}
