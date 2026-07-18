//https://leetcode.com/problems/copy-list-with-random-pointer/description/
// isme deeep copy krna hai..
public class copyListWithRandomPtr {
    public Node copyRandomList(Node head) {
        if (head == null) return null;

        // 1. Insert copied nodes after each original node
        Node temp = head;
        while (temp != null) {
            Node copy = new Node(temp.val);
            copy.next = temp.next;
            temp.next = copy;
            temp = copy.next;
        }

        // 2. Assign random pointers to copied nodes
        temp = head;
        while (temp != null) {
            if (temp.random != null) {
                temp.next.random = temp.random.next;
            }
            temp = temp.next.next;
        }

        // 3. Separate the two lists
        Node dummy = new Node(0);
        Node res = dummy;
        temp = head;

        while (temp != null) {
            res.next = temp.next;
            temp.next = temp.next.next;

            temp = temp.next; // temp.next = temp.next.next mai original list restore hui toh temp ko move krna pdega agle mai
            res = res.next; // because uper vale res.next mai bs attach hi kia hai, move nii hue hai.
        }

        return dummy.next;
    }
}
class Node{
    int val;
    Node next;
    Node random;
    public Node(int val){
        this.val = val;
        this.next = null;
        this.random= null;
    }
}
