//https://leetcode.com/problems/palindrome-linked-list/description/
import Imp.ListNode;

import java.util.List;
//O(n) and o(1)


// SLOW AND FAST
// FROM MID REVERSE THE LL
//COMPARE TWO HALVES
// IF EQUAL THEN BOTH ARE IN PALLINDROME

public class pallindromeLL {
    public boolean isPallindrome(ListNode head){
        if (head == null || head.next == null) return true;
        ListNode slow = head;
        ListNode fast = head;
        while(fast!= null && fast.next!= null){
            slow = slow.next;
            fast = fast.next.next;
        }
        // reverse
        ListNode reversing = reverse(slow);

        ListNode firstHalf = head;
        ListNode secondHalf = reversing;

        while(secondHalf!= null){
            if(firstHalf.val != secondHalf.val){
                return false;
            }
            firstHalf= firstHalf.next;
            secondHalf = secondHalf.next;

        }
        return true;
    }
    private ListNode reverse(ListNode head){
        ListNode prev = null;
        while(head!=null){
            ListNode next = head.next;
            head.next = prev;
            prev = head;
            head = next;
        }
        return prev;
    }
}
