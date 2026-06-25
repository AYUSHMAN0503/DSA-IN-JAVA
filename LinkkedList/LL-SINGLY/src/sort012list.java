import Imp.ListNode;

public class sort012list {
    public static ListNode sortList(ListNode head) {

        if (head == null || head.next == null) {
            return head;
        }

        // Dummy heads
        ListNode zeroD = new ListNode(-1);
        ListNode oneD = new ListNode(-1);
        ListNode twoD = new ListNode(-1);

        // Tails
        ListNode zero = zeroD;
        ListNode one = oneD;
        ListNode two = twoD;

        ListNode temp = head;

        // Step 1: Distribute nodes
        while (temp != null) {

            if (temp.val == 0) {
                zero.next = temp;
                zero = zero.next;
            }
            else if (temp.val == 1) {
                one.next = temp;
                one = one.next;
            }
            else {
                two.next = temp;
                two = two.next;
            }

            temp = temp.next;
        }

        // Step 2: Connect lists

        zero.next = (oneD.next != null) ? oneD.next : twoD.next;
        one.next = twoD.next;
        two.next = null;

        return zeroD.next;
    }

    // Test
    public static void main(String[] args) {

        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(0);
        head.next.next.next = new ListNode(1);
        head.next.next.next.next = new ListNode(2);
        head.next.next.next.next.next = new ListNode(0);

        head = sortList(head);

        ListNode temp = head;
        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}