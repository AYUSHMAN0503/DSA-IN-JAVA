//https://www.geeksforgeeks.org/problems/the-painters-partition-problem1535/1

import java.util.*;

public class painterpartition {
    public int minTime(int[] arr, int k) {
        int low = 0;
        int high = 0;
        for(int i = 0; i<arr.length; i++){
            low = Math.max(low, arr[i]);
            high+=arr[i];
        }
        int ans = high;
        while(low<=high){
            int mid = low + (high-low)/2;
            int painters = countPainters(arr, mid);
            if(painters<=k){// Valid time → try to reduce it
                ans = mid;
                high =mid-1;
            } else {// Too few painters → increase allowed time
                low = mid+1;
            }
        }
        return ans;
    }
    // Count how many painters are needed for a given max time

    static int countPainters(int[] arr, int time){
        int painters = 1;
        int boardPainter = 0;
        for(int i =0; i<arr.length; i++){
            if(boardPainter + arr[i] <= time){
                boardPainter += arr[i];
            } else {
                painters++;
                boardPainter = arr[i];
            }
        }
        return painters;
    }

    public static void main(String[] args) {
        int[] boards = {10, 20, 30, 40};
        int k = 2;

        painterpartition pp = new painterpartition();
        int ans = pp.findLargestMinDistance(boards, k);
        System.out.println("The answer is: " + ans); // Expected: 60
    }
}
