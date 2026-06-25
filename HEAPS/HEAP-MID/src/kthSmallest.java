//import java.util.PriorityQueue;
//import java.util.Collections;

import java.util.*;

public class kthSmallest {
    public int findKthSmallest(int[] nums, int k) {
        // Max Heap (use reverseOrder comparator)
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for (int num : nums) {
            maxHeap.add(num);
            if (maxHeap.size() > k) {
                maxHeap.poll(); // remove largest
            }
        }

        // Top of heap is kth smallest
        return maxHeap.peek();
    }

    public static void main(String[] args) {
        kthSmallest sol = new kthSmallest();
        int[] nums = {25,11,6,8,22,88};
        int k =3;
        System.out.println(sol.findKthSmallest(nums,k));
    }
}
