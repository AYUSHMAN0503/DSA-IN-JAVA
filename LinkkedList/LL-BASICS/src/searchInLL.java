public class searchInLL {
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
    public static boolean search(ListNode head, int target){
        ListNode temp = head;
        while(temp != null){
            if(temp.val == target){
                return true;
            }
            temp = temp.next;
        }
        return false;
    }
}
