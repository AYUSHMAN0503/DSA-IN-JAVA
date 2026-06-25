import java.util.*;

public class kClosestNumbers {
    static List<Integer> kClosest(int[] arr, int n, int k, int x){
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(new Comparator<int[]>() {
            @Override
            public int compare(int[] a, int[] b) {
                if(a[0] == b[0]){
                    return b[1] -a[1];// if distance equal larger value first
                }
                return b[0]-a[0];
            }
        });

        //step 1" insert to heap
        for (int i = 0; i < n; i++) {
            int dist = Math.abs(arr[i] -x);
            maxHeap.add(new int[]{dist, arr[i]});
            if(maxHeap.size()>k) maxHeap.poll();
        }
        //extract results
        List<Integer> results = new ArrayList<>();
        while(!maxHeap.isEmpty()){
            int[] pair = maxHeap.poll();
            results.add(pair[1]);
        }
        Collections.sort(results);
        return results;
    }

    public static void main(String[] args) {
        int[] arr = {5, 6, 7, 8, 9};
        int n = arr.length;
        int k = 3, x = 7;
        List<Integer> ans = kClosest(arr,n,k,x);
        System.out.println(ans);
    }
}
