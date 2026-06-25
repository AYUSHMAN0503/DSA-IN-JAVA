//https://leetcode.com/problems/binary-search/

public class binarySearch {
    public int search(int[] nums, int target) {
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
        return -1;
    }
    //The lower bound algorithm finds the first or the smallest index in a sorted array where the value at that index is greater than or equal to a given key i.e. x.
    public int lowerBound(int[] nums, int target){
        int start = 0;
        int end = nums.length-1;
        int ans = nums.length;
        while(start<= end){
            int mid = start + (end-start)/2;
            if(nums[mid]>=target){
                ans = mid;
                end = mid-1;
            } else {
                start = mid +1;
            }
        }
        return ans;
    }
    //The upper bound of a number is defined as the smallest index in the sorted array where the element is strictly  greater than the given number.
    public int upperBound(int[] nums, int target){
        int start = 0;
        int end = nums.length-1;
        int ans = nums.length;
        while(start<= end){
            int mid = start + (end-start)/2;
            if(nums[mid]>target){
                ans = mid;
                end = mid-1;
            } else {
                start = mid +1;
            }
        }
        return ans;
    }
}