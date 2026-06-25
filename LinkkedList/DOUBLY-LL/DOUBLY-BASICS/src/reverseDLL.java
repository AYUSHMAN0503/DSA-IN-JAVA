public class reverseDLL {
    static class Node{
        int data;
        Node next;
        Node prev;

        Node(int data){
            this.data = data;
        }
    }
    static Node reverss(Node head){
        if(head == null) return null;
        Node temp = head;
        Node newHead = null;
        while(temp!=null){
            Node newNode = temp.next;
            temp.next = temp.prev;
            temp.prev = newNode;

            newHead = temp;
            temp = newNode;
        }
        return newHead;
    }
}
