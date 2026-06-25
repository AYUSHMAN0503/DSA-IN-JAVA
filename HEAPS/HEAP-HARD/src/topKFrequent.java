//https://leetcode.com/problems/top-k-frequent-elements/

import java.util.*;
import java.util.PriorityQueue;

public class topKFrequent {
    public int[] topKFrequento(int[] nums, int k) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        for(int i = 0; i<nums.length; i++){
            freq.put(nums[i], freq.getOrDefault(nums[i], 0) +1);
        }
        PriorityQueue<Integer> minHeap = new PriorityQueue<>((a,b) -> freq.get(a) - freq.get(b)); //Element with smaller frequency comes first.
        for(int key: freq.keySet()){
            minHeap.offer(key);
            if(minHeap.size()>k){
                minHeap.poll(); // remove least frequent
            }
        }
        int[] result = new int[k];
        for(int i = k-1; i>=0; i--){
            result[i] = minHeap.poll();
        }
        return result;
    }

    public static void main(String[] args) {
        int[] nums = {1,1,1,2,2,3};
        int k =2;
        topKFrequent sol = new topKFrequent();
        int[] ans = sol.topKFrequento(nums,k);
        System.out.println(Arrays.toString(ans));
    }
}
