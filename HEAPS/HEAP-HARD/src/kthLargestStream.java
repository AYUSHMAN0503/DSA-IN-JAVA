//https://www.youtube.com/watch?v=3Bge5OCcXUk

import java.util.PriorityQueue;

public class kthLargestStream {
    private PriorityQueue<Integer> minHeap = new PriorityQueue<>();
    private int K;
    public void KthLargest(int k, int[] nums) {
        K=k;
        for (int i = 0; i < nums.length; i++) {
            minHeap.offer(nums[i]);
            if(minHeap.size()>k){
                minHeap.poll();
            }
        }
    }

    public int add(int val) {
        minHeap.offer(val);
        if(minHeap.size()>K){
            minHeap.poll();
        }
        return minHeap.peek();
    }
}
