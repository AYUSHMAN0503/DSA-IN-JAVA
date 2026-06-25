public class delAllOccurances {
    static class Node{
        int data;
        Node next;
        Node prev;

        Node(int data){
            this.data = data;
        }
    }
    static Node delete(Node head, int key){
        Node temp = head;
        while(temp!=null){
            Node nextNode = temp.next;
            if(temp.data == key){
                if(temp == head){// deleting head
                    head = temp.next;
                }
                //fix previous link
                if(temp.prev!=null){
                    temp.prev.next = temp.next;
                }
                // fix next link
                if(temp.next!=null){
                    temp.next.prev = temp.prev;
                }
            }
            temp = nextNode;
        }
        return head;
    }


}
