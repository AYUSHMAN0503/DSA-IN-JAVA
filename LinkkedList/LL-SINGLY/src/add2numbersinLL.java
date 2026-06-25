//https://leetcode.com/problems/add-two-numbers/description/
//https://www.youtube.com/watch?v=KMS0WFxrsT8


import Imp.ListNode;
//O(max of n,m)
public class add2numbersinLL {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode();
        ListNode temp = dummy;
        int carry = 0;

        while(l1!= null || l2!=null){
            int sum = 0+carry;

            if(l1!=null){
                sum+=l1.val;
                l1 = l1.next;
            }
            if(l2!=null){
                sum+=l2.val;
                l2 = l2.next;
            }

            carry = sum/10;
            sum = sum%10;
            temp.next = new ListNode(sum);
            temp = temp.next;
        }
        if(carry == 1) temp.next = new ListNode(1);
        return dummy.next;
    }
}
