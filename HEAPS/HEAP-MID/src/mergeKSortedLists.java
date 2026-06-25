//https://leetcode.com/problems/merge-k-sorted-lists/description/

import java.util.List;
import java.util.PriorityQueue;
public class mergeKSortedLists {
    public static class ListNode{
        int val;
        public ListNode next;
        public ListNode(){}
        public ListNode(int val){
            this.val = val;
        }
        public ListNode(int val, ListNode next){
            this.val = val;
            this.next = next;
        }
    }
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> minHeap = new PriorityQueue<>((a,b) -> a.val -b.val);
        //step 1: insert head of each list into the heap
        for (int i = 0; i < lists.length; i++) {
            if(lists[i] != null){
                minHeap.add(lists[i]);
            }
        }
        // create a dummy
        ListNode dummy = new ListNode(0);
        //👉 dummy is NOT part of the actual answer.
        //👉 It is just a helper node sitting before the real head.
        ListNode tail = dummy;
        // extract min, attach to result
        while(!minHeap.isEmpty()){
            ListNode node = minHeap.poll();
            tail.next = node;
            tail = tail.next;
            if(node.next != null){
                minHeap.add(node.next);
            }
        }
        return dummy.next;
    }

    public static void main(String[] args) {
        ListNode l1 = new ListNode(1, new ListNode(5, new ListNode(7)));
        ListNode l2 = new ListNode(4, new ListNode(6, new ListNode(8)));
        ListNode[] lists = {l1, l2};
        mergeKSortedLists sol = new mergeKSortedLists();
        ListNode result = sol.mergeKLists(lists);

        while(result != null){
            System.out.print(result.val + " -> ");
            result = result.next;
        }
        System.out.println("null");
    }
}
