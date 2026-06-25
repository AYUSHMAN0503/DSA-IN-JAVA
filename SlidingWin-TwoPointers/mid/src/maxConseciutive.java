public class maxConseciutive {
    public int longestOnes(int[] nums, int k){
        int left = 0, right = 0;
        int zeros  = 0;
        int maxLen = 0;

        while(right<nums.length){
            //expand
            if(nums[right] == 0) zeros++;
            // shrink window if more than k zeros
            while(zeros>k){
                if(nums[left] ==0){
                    zeros--;
                }
                left++;
            }
            //update max length
            maxLen = Math.max(maxLen, right-left+1);
            right++;
        }
        return maxLen;
    }
}

