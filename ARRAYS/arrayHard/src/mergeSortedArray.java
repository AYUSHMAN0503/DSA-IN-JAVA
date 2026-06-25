//https://leetcode.com/problems/merge-sorted-array/description/

public class mergeSortedArray {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;         // Pointer for nums1's actual elements
        int j = n - 1;         // Pointer for nums2
        int k = m + n - 1;     // Pointer for placement in nums1
        // Merge in reverse from the end
        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) {
                nums1[k--] = nums1[i--];
            } else {
                nums1[k--] = nums2[j--];
            }
        }
        // If nums2 is left (nums1 is already in place)
        while (j >= 0) {
            nums1[k--] = nums2[j--];
        }
    }
}
