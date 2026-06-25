
// using two pointers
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
