//https://www.geeksforgeeks.org/problems/find-pairs-with-given-sum-in-doubly-linked-list/1

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class pairSum {
    static class Node{
        int data;
        Node next;
        Node prev;

        Node(int data){
            this.data = data;
        }
    }
    public static ArrayList<ArrayList<Integer>> findPairsWithGivenSum(int target, Node head) {
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        if(head == null) {
            return result;
        }
        Node right = head;
        while(right.next!=null){
            right = right.next;
        }
        Node left = head;

        while(left!=null && right!=null && left!= right && right.next != left) {
            int sum = left.data + right.data;
            if(sum == target){
                result.add((ArrayList<Integer>) Arrays.asList(left.data, right.data));

                left = left.next;
                right = right.prev;
            }
            else if (sum<target){
                left = left.next;
            } else {
                right =right.prev;
            }
        }
        return result;
    }
}
