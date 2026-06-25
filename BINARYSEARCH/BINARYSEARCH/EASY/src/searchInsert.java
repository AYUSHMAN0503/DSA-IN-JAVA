//https://leetcode.com/problems/search-insert-position/

public class searchInsert {
    public int SearchInsert(int[] nums, int target) {
        int start = 0;
        int end = nums.length-1;

        while(start<=end){
            int mid = start + (end-start)/2;
            if(target < nums[mid]){
                end = mid - 1;
            } else if(target>nums[mid]){
                start = mid +1;
            } else {
                return mid;
            }
        }
        return start; //f not found, when the loop ends, start will be at the position where the target should be inserted to maintain sorted order.
    }
}

//O(log n)
