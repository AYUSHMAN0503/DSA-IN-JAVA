//https://leetcode.com/problems/kth-largest-element-in-an-array/

import java.util.PriorityQueue;
import java.util.*;

public class KthlargesteleInArray {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num: nums) {
            minHeap.add(num);
            if(minHeap.size()>k){
                minHeap.poll();
            }
        }
        return minHeap.peek();
    }

    public static void main(String[] args) {
        KthlargesteleInArray sol = new KthlargesteleInArray();
        int[] nums = {3,2,1,5,6,4};
        int[] numss ={10,20,8,5,22};
        int k =2;
        System.out.println(sol.findKthLargest(numss,k));

    }
}
