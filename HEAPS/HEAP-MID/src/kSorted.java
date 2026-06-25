//https://www.geeksforgeeks.org/problems/k-sorted-array1610/1

import javax.sound.midi.Soundbank;
import java.util.PriorityQueue;

public class kSorted {
    static void isKSortedArray(int[] arr, int n, int k) {
        n = arr.length;
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        int index = 0;

        // inssert k+1 elements into the minHeap
        for (int i = 0; i <=k && i<n ; i++) {
            minHeap.add(arr[i]);
        }
        //process remaining elements
        for (int i = k+1; i < n; i++) {
            arr[index++] = minHeap.poll();
        }
        //EXTRACT FROM LOOP
        while(!minHeap.isEmpty()){
            arr[index++] = minHeap.poll();
        }
    }
    public static void printArray(int[] arr){
        for(int x : arr) System.out.print(x + " ");
        System.out.println();
    }
}
