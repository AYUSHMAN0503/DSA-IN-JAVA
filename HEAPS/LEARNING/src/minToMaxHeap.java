//https://www.geeksforgeeks.org/problems/convert-min-heap-to-max-heap-1666385109/1

public class minToMaxHeap {
    //ensures Left subtree and right subtree are already Max Heaps.
    static void maxHeapify(int[] arr, int i, int N){
        int left = 2*i+1;
        int right = 2*i+2;
        int largest =i;
        // If left child exists and is greater than parent
        if(left<N && arr[left]>arr[largest]){
            largest = left;
        }
        // If right child exists and is greater than current largest
        if(right<N && arr[right]>arr[largest]){
            largest = right;
        }
        // If either left or right child is larger than parent
        if(largest != i){
            // swap parent with the larger child
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;
            //recursively heapify
            maxHeapify(arr, largest, N);
        }
    }
    // Convert a Min Heap to Max Heap
    static void convertMinToMaxHeap(int N, int[] arr) {
        // Start from last internal node and move upward
        for (int i = (N-2)/2; i >=0 ; i--) {
            maxHeapify(arr,i,N);
        }
    }
    // Utility function to print heap
    static void printHeap(int arr[], int N) {
        for (int i = 0; i < N; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
