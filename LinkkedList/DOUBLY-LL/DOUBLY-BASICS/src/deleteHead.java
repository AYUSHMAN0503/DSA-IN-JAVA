public class deleteHead {
    static class Node{
        int data;
        Node next;
        Node prev;

        Node(int data){
            this.data = data;
        }
    }
    public static Node delHead(Node head){
        if(head == null) return null;
        head = head.next; // move head by once so the head is the second one and we can now remove the first.
        if(head!=null){
            head.prev=null;
        }
        return head;
    }
}
