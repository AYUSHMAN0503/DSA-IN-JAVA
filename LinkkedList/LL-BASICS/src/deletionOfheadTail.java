public class deletionOfheadTail {
    public static class ListNode{
        int val;
        ListNode next;

        ListNode(){}
        ListNode(int val){
            this.val = val;
        }
        ListNode(int val, ListNode next){
            this.val = val;
            this.next = next;
        }
    }
    public static ListNode deleteHead(ListNode head, int val){
        if(head == null){
            return null; // empty
        }
        head = head.next;
        return head;
    }
    public static ListNode deleteTail(ListNode head, int val){
        if(head == null){
            return null;
        }
        if(head.next == null){
            return null;
        }

        ListNode temp = head;
        while(temp.next.next != null){
            temp = temp.next;
        }
        temp.next = null;
        return head;
    }

}
