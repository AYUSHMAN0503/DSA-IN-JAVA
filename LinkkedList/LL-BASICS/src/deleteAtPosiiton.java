public class deleteAtPosiiton {
    public static class ListNode{
        int val;
        ListNode next;
        ListNode(){}
        ListNode(int val){
            this.val = val;
        }
        ListNode(int val, ListNode next){
            this.val =val;
            this.next = next;
        }
    }
    public ListNode delete(ListNode head, int pos){
        if(head == null) return null;
        if(pos == 1){
            return head.next;
        }
        ListNode temp = head;
        int count = 1;
        while(temp.next != null && count<pos-1){
            temp = temp.next;
            count++;
        }
        if(temp.next == null) return head;
        temp.next = temp.next.next;
        return head;
    }
}
