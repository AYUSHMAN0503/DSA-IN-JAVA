//https://leetcode.com/problems/remove-duplicates-from-sorted-array/description/

public class removeDuplicates{
    public static void main(String[] args) {
        int nums[] = {1,1,1,2,2,3,4};
        Solution sol = new Solution();
        int k = sol.removeDuplicates(nums);
        System.out.print("Expected Array: ");

        for(int i = 0; i<k; i++){
            System.out.print(nums[i] + "");
        }
    }
}
//brute = use set
//optimal = two pointers
class Solution {
    public int removeDuplicates(int [] nums) {
        int i =0;
        for(int j =1; j< nums.length; j++){
            if(nums[i] != nums[j]){
                i++;
                nums[i] = nums[j]; // move krdia. so that the forward places are filled
            }
        }
        return i+1;
    }

    public int removeDuplicatesPrac(int[] nums){
        int i =0;
        for (int j = 1; j < nums.length; j++) {
            if(nums[i] != nums[j]){
                i++;
                nums[i] = nums[j];
            }
        }
        return i+1;
    }
}
