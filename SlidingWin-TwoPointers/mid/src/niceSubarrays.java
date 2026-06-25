//https://leetcode.com/problems/count-number-of-nice-subarrays/description/

public class niceSubarrays {
    public int numberOfSubarrays(int[] nums, int k) {
        return atMost(nums,k) - atMost(nums,k-1);
    }
    private int atMost(int[]nums, int k){
        int left = 0, res =0, odds = 0;
        for(int right = 0; right<nums.length; right++){
            if(nums[right]%2 == 1) odds++; // count odd

            while(odds>k){
                if(nums[left]%2 == 1) odds--;
                left++;
            }
            res += (right-left+1);
        }
        return res;
    }
}
