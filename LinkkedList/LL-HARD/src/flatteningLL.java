//https://www.geeksforgeeks.org/problems/flattening-a-linked-list/1

import Imp.ListNode;
//O(n * M)

import java.util.List;

public class flatteningLL {
    ListNode1 flatten(ListNode1 root){
        if(root == null  || root.next == null){
            return root;
        }

        //recursively flatten the next list
        root.next = flatten(root.next);
        // merge current list with flattened next list
        root = mergeTwoLists(root, root.next);
        return root;
    }
    // merge two sorted lisgts
    ListNode1 mergeTwoLists(ListNode1 a, ListNode1 b){
        //uses a dummy node to simplify handling the head of the result.
        //It compares a.data and b.data and builds a new .bottom chain with the smaller values first.
        ListNode1 dummy = new ListNode1(0);
        ListNode1 temp = dummy;

        while(a!=null && b!= null){
            if(a.val < b.val){
                temp.bottom = a;
                a = a.bottom;
            } else{
                temp.bottom = b;
                b = b.bottom;
            }
            temp = temp.bottom;
        }

        if(a!=null) {
            temp.bottom = a;
        } else {
            temp.bottom = b;
        }
        return dummy.bottom;
    }

}

class ListNode1 {
    int val;
    ListNode1 next;
    ListNode1 bottom;

    ListNode1(int val) {
        this.val = val;
        this.next = null;
        this.bottom = null;
    }
}
