 //https://leetcode.com/problems/median-of-two-sorted-arrays/description/

public class medianOfTwoSorted {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
            // Binary search is done on the smaller array to keep time complexity low.
            // 4 elements (log4) better than 6 elements (log6)
            // If nums1 is larger, we swap the arrays by calling the function again with flipped parameters.
        }

        int m = nums1.length;
        int n = nums2.length;
        int totalLeft = (m + n + 1) / 2; // total elements on left side of partition
        // Example: If m+n = 7, then totalLeft = 4, i.e., left half has 4 elements, right has 3.

        // binary search
        int start = 0;
        int end = m;
        while (start <= end) {
            int mid1 = (start + end) / 2;
            int mid2 = totalLeft - mid1;

            int l1 = (mid1 == 0) ? Integer.MIN_VALUE : nums1[mid1 - 1];
            // If mid1 is 0, then left1 gets the value Integer.MIN_VALUE.
            int l2 = (mid2 == 0) ? Integer.MIN_VALUE : nums2[mid2 - 1];
            int r1 = (mid1 == m) ? Integer.MAX_VALUE : nums1[mid1];
            int r2 = (mid2 == n) ? Integer.MAX_VALUE : nums2[mid2];

            if (l1 <= r2 && l2 <= r1) {
                // even or odd total length
                int maxLeft = Math.max(l1, l2);
                int minRight = Math.min(r1, r2);
                if ((m + n) % 2 == 0) {
                    return (maxLeft + minRight) / 2.0;
                } else {
                    return maxLeft;
                }
            }
            // adjust search space
            else if (l1 > r2) {
                end = mid1 - 1;
            } else {
                start = mid1 + 1;
            }
        }

        return 0.0; // fallback for invalid inputs (should never hit this for valid input)
    }
    // this one below is brute one, read the upper one for interviews, lower one for coding oa's since its easier
    public double findMedianSortedArraysBrute(int[] nums1, int[] nums2){
        int n = nums1.length;
        int m = nums2.length;
        int[] merged = new int[n+m];
        for(int i =0; i<n; i++){
            merged[i] = nums1[i];
        }
        for(int i =0; i<m; i++){
            merged[n+i] = nums2[i];
        }
        Arrays.sort(merged);
        int total = merged.length;
        if(total%2 == 1){
            return merged[total/2];
        }
        int mid1= merged[total/2 -1];
        int mid2 = merged[total/2];
        return (mid1+mid2) / 2.0;
    }
    public static void main(String[] args) {
        medianOfTwoSorted sol = new medianOfTwoSorted();
        int[] nums1 = {1,3};
        int[] nums2 = {2,4,5,6};

        System.out.println(sol.findMedianSortedArrays(nums1, nums2));
    }

}
