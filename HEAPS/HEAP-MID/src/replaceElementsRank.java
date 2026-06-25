//https://www.geeksforgeeks.org/problems/replace-elements-by-its-rank-in-the-array/1

import java.util.Arrays;
import java.util.HashMap;
import java.util.PriorityQueue;

public class replaceElementsRank {
    static int[] replaceWithRank(int[] arr, int N) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int i = 0; i < N; i++) {
            minHeap.offer(arr[i]);
        }

        HashMap<Integer, Integer> map = new HashMap<>(); //<val, rank>
        int rank = 1;

        while(!minHeap.isEmpty()){
            int val = minHeap.poll();
            if(!map.containsKey(val)){ // val is key, rank is value
                map.put(val,rank);
                rank++;
            }
        }
        int[] result = new int[N];
        for (int i = 0; i < N; i++) {
            result[i] = map.get(arr[i]); // gets the rank
        }
        return result;
    }

    public static void main(String[] args) {
        replaceElementsRank sol = new replaceElementsRank();
        int[] arr = new int[]{10,5,66,2,33};
        int N = 5;
        int[] res = replaceWithRank(arr, N);
        System.out.println(Arrays.toString(res));


    }
}
