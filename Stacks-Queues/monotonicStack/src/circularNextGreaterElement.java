//https://leetcode.com/problems/next-greater-element-ii/
//O(N) in both cases

// LeetCode: Next Greater Element II
// Time Complexity: O(n)
// Space Complexity: O(n)

import java.util.Stack;

public class circularNextGreaterElement {

    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;              // Length of the input array
        int[] nge = new int[n];           // Output array to store Next Greater Elements
        Stack<Integer> st = new Stack<>();
        // Monotonic stack (stores potential next greater elements)
        // It will store values (not indices)

        // We traverse from right to left
       // Why 2*n-1?
        // Because the array is circular, so we simulate two rounds
        for (int i = 2 * n - 1; i >= 0; i--) {
           // nums[i % n] gives circular behavior
            // Example: if n=3 → indices accessed will be 2,1,0,2,1,0
            // Remove all elements from stack that are
            // smaller or equal to current element
            // Because they can never be the "next greater"
            while (!st.isEmpty() && st.peek() <= nums[i % n]) {
                st.pop();
            }
            // We only fill answers during the second half of traversal
            // (i.e., when i < n)
            // First half is only used to prepare stack
            if (i < n) {
                // If stack is not empty,
                // top element is the next greater element
                if (!st.isEmpty()) {
                    nge[i] = st.peek();
                }
                // If stack is empty,
                // no greater element exists
                else {
                    nge[i] = -1;
                }
            }
            // Push current element into stack
            // So it can act as candidate
            // for elements on its left
            st.push(nums[i % n]);
        }
        // Return final next greater array
        return nge;
    }
}