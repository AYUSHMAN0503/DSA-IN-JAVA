//https://www.geeksforgeeks.org/problems/minimum-cost-of-ropes-1587115620/1

import java.util.PriorityQueue;

public class mincosofRopes {
    public static int minCost(int[] arr) {
        int n = arr.length;
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int i = 0; i < n; i++) {
            minHeap.offer(arr[i]);
        }
        int res = 0;
        while(minHeap.size()>1){
            int first = minHeap.poll();
//            System.out.println(first);
            int second = minHeap.poll();
//            System.out.println(second);
            res += first+second;
//            System.out.println(res);
            minHeap.offer(first+second);
        }
        return res;
    }
    public static void main(String[] args) {

        int[] arr = {4, 3, 2, 6};
        System.out.println(minCost(arr));
    }
}
