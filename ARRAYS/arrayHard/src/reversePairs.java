//https://leetcode.com/problems/reverse-pairs/description/
import java.util.*;

public class reversePairs {
    public int ReversePairs(int[] nums) {
        int n = nums.length;
        return mergeSort(nums, 0 ,n-1);
    }
    private int mergeSort(int[] nums, int low , int high){
        if(low >= high) return 0;
        int count = 0;
        int mid = (low+ high)/2;
        count += mergeSort(nums, low, mid);
        count += mergeSort(nums, mid+1, high);
        count += countPairs(nums, low, mid, high);
        merge(nums, low, mid, high);
        return count;
    }
    private int countPairs(int[] nums, int low, int mid, int high){
        int count = 0;
        int right = mid +1;
        for (int i = low; i<= mid; i++){
            while (right <= high && (long) nums[i] > 2L * nums[right]) {
                right++;
            }
            count += (right - (mid + 1));
        }
        return count;
    }
    private void merge(int[] nums, int low, int mid, int high) {
        int left = low;
        int right = mid + 1;
        int[] merged = new int[high - low + 1];
        int idx = 0;

        while (left <= mid && right <= high) {
            if (nums[left] <= nums[right]) {
                merged[idx++] = nums[left++];
            } else {
                merged[idx++] = nums[right++];
            }
        }
        while (left <= mid) {
            merged[idx++] = nums[left++];
        }
        while (right <= high) {
            merged[idx++] = nums[right++];
        }
        for (int i = 0; i < merged.length; i++) {
            nums[low + i] = merged[i];
        }
    }
    public static void main(String[] args) {
        reversePairs sol = new reversePairs();
        int[] nums = {1,3,2,3,1};
        int result = sol.ReversePairs(nums);
        System.out.println(result);
    }
}
