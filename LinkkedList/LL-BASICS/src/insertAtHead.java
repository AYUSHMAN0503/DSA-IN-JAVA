public class insertAtHead {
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
    public static ListNode insertHead(ListNode head, int val){
        ListNode newNode = new ListNode(val);
        newNode.next = head;
        head = newNode;

        return head;
    }

    public static void main(String[] args) {
        //initial ll
        ListNode head = new ListNode(2);
        head.next = new ListNode(3);
        head.next.next = new ListNode(5);

        //insert new head
        ListNode newNode = new ListNode(1);
        newNode.next = head;
        head = newNode;

        //print
        ListNode temp = head;
        while(temp != null){
            System.out.print(temp.val + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }
}
