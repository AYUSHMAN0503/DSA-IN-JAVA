import java.util.HashMap;

// using two pointers : only work for positive values
public class longestSubArrayWithSumK {
    public int longestSubarray(int[] nums, int k){
        int n = nums.length;
        int left =0, right = 0;
        int maxLen = 0;
        int sum = nums[0];

        while(right < n){
            //shrink the window if sum exceeds k
            while(left<=right && sum>k){
                sum -= nums[left];
                left++;
            }
            // update the max length if sum is equal to k
            if(sum == k){
                maxLen = Math.max(maxLen, right - left+1);
            }
            // push the window
            right++;
            if(right < n){
                sum+= nums[right];
            }
        }
        return maxLen;
    }
}
// prefix sum + hashmap for negative values inclusion too
class Negative{
    public int longesstSubArray(int[] arr, int k){
        HashMap<Integer, Integer> map = new HashMap<>();
        int prefixSum = 0;
        int maxLen = 0;
        for(int i =0; i<arr.length; i++){
            prefixSum += arr[i];

            if(prefixSum == k){
                maxLen = i +1;
            }
            if(map.containsKey(prefixSum - k)){
                int len = i-map.get(prefixSum-k);
                maxLen = Math.max(maxLen, len);
            }
            if(!map.containsKey(prefixSum)){
                map.put(prefixSum, i);
            }
        }
        return maxLen;
    }

}
