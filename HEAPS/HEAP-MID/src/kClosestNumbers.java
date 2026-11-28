//https://leetcode.com/problems/find-k-closest-elements/

import java.util.*;

public class kClosestNumbers {
    public static List<Integer> findClosestElements(int[] arr, int k, int x) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->{
            int diffA = Math.abs(a-x);
            int diffB =Math.abs(b-x);
            if(diffB!= diffA){
                return diffB - diffA;
            }
            return b -a;
        });
        for(int i = 0; i<arr.length; i++){
            pq.offer(arr[i]);
            if(pq.size()>k){
                pq.poll();
            }
        }
        List<Integer> result = new ArrayList<>();
        while(!pq.isEmpty()){
            result.add(pq.poll());
        }
        Collections.sort(result);
        return result;
    }
    public static void main(String[] args) {
        int[] arr = {5, 6, 7, 8, 9};
        int n = arr.length;
        int k = 3, x = 7;
        List<Integer> ans = findClosestElements(arr,k,x);
        System.out.println(ans);
    }
}
