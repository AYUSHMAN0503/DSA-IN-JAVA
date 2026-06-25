//https://leetcode.com/problems/single-element-in-a-sorted-array/
// o(log n) O(1)
public class singleElement {
    public int singleNonDuplicate(int[] nums) {
        int start = 0;
        int end = nums.length-1;
        while (start<end){
            int mid = start + (end-start)/2;

            //make sure the mid is even so it can be first of pair
            if(mid%2 == 1){
                mid--;
            }
            if(nums[mid] == nums[mid+1]){
                //valid pair
                start = mid + 2;
            } else{
                end = mid;
            }
        }
        return nums[start];
    }
}
