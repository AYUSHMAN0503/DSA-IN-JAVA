//https://leetcode.com/problems/next-permutation/description/

public class nxtPermutaion {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int ind = -1;

        for (int i = n-2; i >= 0; i--) { // coz n-2 is the second last element and hence the last element where you can actually place partition
            if(nums[i]<nums[i+1]){
                ind = i;
                break;
            }
        }

        // If no such element found, reverse the whole array
        if(ind == -1){
            reverse(nums, 0, n-1);
            return;
        }

        // step2: find element just larger than nums[ind] from the back
        for (int i = n-1; i > ind; i--) {
            if(nums[i] > nums[ind]){
                int temp = nums[i];
                nums[i] = nums[ind];
                nums[ind] = temp;
                break;
            }
        }

        // step 3: reverse the suffix at ind+1
        reverse(nums, ind+1, n-1);
    }

    private void reverse(int[] nums, int start, int end){
        while(start<end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
}
