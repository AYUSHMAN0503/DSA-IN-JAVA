import Imp.ListNode;

//https://www.geeksforgeeks.org/problems/find-length-of-loop/
//O(n) and O(1)..
public class lengthOFLoop {
    public int countNodesinLoop(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while(fast!=null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                int cnt = 0;
                fast = fast.next;
                while(slow!=fast){
                    cnt++;
                    fast = fast.next;
                }
                return cnt;
            }
        }
        return -1;
    }
}

