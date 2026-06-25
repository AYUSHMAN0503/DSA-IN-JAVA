

public class insertAtPosition {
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
    public static ListNode insertAtPos(ListNode head, int val, int pos){
        ListNode newNode = new ListNode(val);
        if(pos == 1){
            newNode.next = head;
            return newNode;
        }
        ListNode temp = head;
        int count = 1;
        while(temp != null && count<pos-1){
            temp = temp.next;
            count++;
        }
        if(temp == null) return head; // invalid position
        newNode.next = temp.next;
        temp.next = newNode;

        return head;
    }
}
