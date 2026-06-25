//https://leetcode.com/problems/reverse-linked-list/description/

import Imp.ListNode;
import java.util.LinkedList;

public class revLinkedList {

    public ListNode reverseList(ListNode head){
        ListNode temp = head;
        ListNode prev = null;
        while(temp != null){
            ListNode front = temp.next;
            temp.next = prev;
            prev = temp;
            temp = front;
        }
        return prev;
    }
    public void display(ListNode head){
        ListNode temp = head;
        while(temp!=null){
            System.out.print(temp.val+" -> ");
            temp = temp.next;
        }
        System.out.println("The END");
    }

    public static void main(String[] args) {
        revLinkedList sol = new revLinkedList();
        ListNode head = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
        sol.display(head);

        ListNode reversed = sol.reverseList(head);
        sol.display(reversed);
    }
}
