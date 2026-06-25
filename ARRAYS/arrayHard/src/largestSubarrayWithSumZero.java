//https://www.geeksforgeeks.org/problems/largest-subarray-with-0-sum/1

import java.util.HashMap;

public class largestSubarrayWithSumZero {
    int maxLength(int arr[]) {
        int n = arr.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        int prefixSum = 0;
        int maxLength = 0;
        for(int i =0; i<n; i++){
            prefixSum+= arr[i];
            //prefix sum becomes 0
            if(prefixSum == 0){
                maxLength = i+1;
            }
            //prefix sum seen before
            if(map.containsKey(prefixSum)){
                int prevIndex = map.get(prefixSum);
                maxLength = Math.max(maxLength, i - prevIndex);
            } else map.put(prefixSum, i);
        }
        return maxLength;
    }
}
