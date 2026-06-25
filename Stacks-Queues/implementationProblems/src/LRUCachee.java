//https://leetcode.com/problems/lru-cache/
//O(n) and O(1) space and time note carefully..
import java.util.*;
public class LRUCachee {
    class Node{
        int key, value;
        Node prev, next;
        Node(int k, int v){
            key =k;
            value= v;
        }
    }
    private int capacity;
    private Map<Integer, Node> map;
    private Node head, tail;
    public void LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();
        head = new Node(0,0); // dummy head
        tail = new Node(0,0); // dummy tail
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        if(!map.containsKey(key)) return -1;

        Node node = map.get(key);
        remove(node);
        insertToFront(node);
        return node.value;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            remove(map.get(key));
            map.remove(key);// remove old node
        }

        if (map.size() == capacity) {
            // remove least recently used from DLL and map
            map.remove(tail.prev.key);
            remove(tail.prev);
        }

        Node newNode = new Node(key, value);
        insertToFront(newNode);
        map.put(key, newNode);

    }
    private void remove(Node node){
        node.prev.next = node.next;
        node.prev=head;
    }
    private void insertToFront(Node node)

    {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }
}
/*🔹 get(key):
If key exists:

Move node to front of DLL (mark as most recently used)

Return value

Else return -1

🔹 put(key, value):
If key exists:

Update value, move node to front

If new key:

If capacity full:

Remove the tail node (least recently used)

Add new node to front

Update map

*/
/* To achieve O(1) operations:

We need constant-time access → use a HashMap.

We need to track usage order (most recently used to least) → use a Doubly Linked List.

🔧 Data Structures:
HashMap:

Maps key → Node (containing key & value)

O(1) access to nodes

Doubly Linked List:

Maintains order: head = most recently used, tail = least recently used

O(1) add/remove operations with pointers

*/
