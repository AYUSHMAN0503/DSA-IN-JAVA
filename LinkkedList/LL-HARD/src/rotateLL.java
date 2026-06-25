//https://leetcode.com/problems/rotate-list/description/
import Imp.ListNode;
//O(n) and O(1)...
public class rotateLL {

    public ListNode rotateRight(ListNode head, int k) {
        if(head ==null|| head.next == null || k == 0)return head;

        int length = 1;
        ListNode tail = head; //Step 2: Compute Length & Tail
        while(tail.next != null){ // travese krega ye lilst ko
            tail = tail.next;
            length++;
        }
        tail.next = head; // reached the end, link it to head to make it a circular ll
        //1 → 2 → 3 → 4 → 5
        //↑________________↓
        //(circular)
        k = k%length; //🔸 Step 3: Calculate new tail's position
        //k = k % length = 2 % 5 = 2
        //skip = length - k = 5 - 2 = 3

        int skip = length - k;
        ListNode newTail = head;
        for (int i = 0; i < skip -1; i++) {
            newTail = newTail.next; // new tail aaya 3
        }
        ListNode newHead = newTail.next; //4
        newTail.next = null;
        return newHead;
    }
}
