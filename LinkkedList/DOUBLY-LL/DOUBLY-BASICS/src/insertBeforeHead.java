public class insertBeforeHead {
    static class Node{
        int data;
        Node next;
        Node prev;

        Node(int data){
            this.data = data;
        }
    }
    public static Node insert(Node head, int val){
        Node newNode = new Node(val);
        if(head == null) return newNode;

        newNode.next = head;
        newNode.prev = null;
        head.prev = newNode;
        return newNode;
    }
}
