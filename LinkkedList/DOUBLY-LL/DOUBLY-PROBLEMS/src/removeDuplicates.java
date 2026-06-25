public class removeDuplicates {
    static class Node{
        int data;
        Node next;
        Node prev;

        Node(int data){
            this.data = data;
        }
    }
    Node removeDuplicates(Node head) {
        if (head == null) return head;
        Node temp = head;
        while (temp != null && temp.next != null) {
            if (temp.data == temp.next.data) {
                Node duplicate = temp.next;
                // Remove duplicate
                temp.next = duplicate.next;
                if (duplicate.next != null) {
                    duplicate.next.prev = temp;
                }
            }
            else {
                temp = temp.next;
            }
        }
        return head;
    }
}
