public class insertAtTail {
     static class ListNode{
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
    public static ListNode insertAtTail(ListNode head, int val){
        ListNode newNode = new ListNode(val);
        if(head == null){ // list is empty
            return newNode;
        }
        //traverse to last node
        ListNode temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = newNode; //attach new node
        return head;
    }
}
