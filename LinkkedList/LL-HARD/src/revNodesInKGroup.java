//https://leetcode.com/problems/reverse-nodes-in-k-group/description/
import Imp.ListNode;
public class revNodesInKGroup {
    public ListNode reverseKGroup(ListNode head, int k) {
        if(head == null || k == 1){
            return head;
        }
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode groupPrev = dummy; //🔸 This pointer will keep track of the node before the current group being reversed. It helps reconnect the reversed group to the rest of the list.
        while(true){
            ListNode kth = getKthNode(groupPrev, k);
            if(kth == null) break; // not enough nodes to reverse
                ListNode groupNext = kth.next;
                ListNode prev = groupNext;
                ListNode curr = groupPrev.next;

                while(curr != groupNext){
                    ListNode temp = curr.next;
                    curr.next = prev;
                    prev = curr;
                    curr = temp;
                }
                ListNode temp = groupPrev.next;
                groupPrev.next = kth;
                groupPrev = temp;
            }
            return dummy.next;
        }
    private ListNode getKthNode(ListNode start, int k) {
        while (start != null && k > 0) {
            start = start.next;
            k--;
        }
        return start;
    }
}
