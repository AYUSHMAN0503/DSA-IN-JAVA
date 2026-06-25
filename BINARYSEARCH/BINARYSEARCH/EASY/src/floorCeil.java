//Time: O(log n)
//
//Space: O(1)

public class floorCeil {
    public Integer floor(int[] nums, int target){
        //Return the value (not index) of the largest element
        //that is ≤ target.
        int start = 0;
        int end = nums.length-1;
        Integer ans = null;

        while (start<=end){
            int mid = start + (end-start)/2;
            if(nums[mid]<=target){
                ans = nums[mid];
                start = mid +1; //try to find bigger one
            }else{
                end = mid -1;
            }
        }
        return ans;
    }
    public Integer ceil(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1;
        Integer ans = null;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (nums[mid] >= target) {
                ans = nums[mid];      // possible ceil
                end = mid - 1;        // try to find smaller one
            } else {
                start = mid + 1;
            }
        }
        return ans;
    }

}
