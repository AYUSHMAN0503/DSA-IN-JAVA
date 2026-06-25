//https://leetcode.com/problems/sum-of-subarray-ranges/
// very similar to subarray minimum question
// isme sum of maximum bhi find out karo
// then sum(max) - sum(min)
//O(n) in both cases.....
import java.util.Stack;

class sumOfSubArrayrange {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        int[] NSLmin = new int[n];
        int[] NSRmin = new int[n];
        int[] NGL = new int[n]; // Next Greater to Left
        int[] NGR = new int[n]; // Next Greater to Right

        Stack<Integer> st = new Stack<>();

        // NSL for Minimum
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && nums[st.peek()] > nums[i]) st.pop();
            NSLmin[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        st.clear();
        // NSR for Minimum
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && nums[st.peek()] >= nums[i]) st.pop();
            NSRmin[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }
        st.clear();
        // NGL: Next Greater to Left (for maximum contribution)
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && nums[st.peek()] < nums[i]) st.pop();
            NGL[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        st.clear();
        // NGR: Next Greater to Right (for maximum contribution)
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && nums[st.peek()] <= nums[i]) st.pop();
            NGR[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }
        long minSum = 0, maxSum = 0;
        for (int i = 0; i < n; i++) {
            long leftMin = i - NSLmin[i];
            long rightMin = NSRmin[i] - i;
            minSum += (long) nums[i] * leftMin * rightMin;

            long leftMax = i - NGL[i];
            long rightMax = NGR[i] - i;
            maxSum += (long) nums[i] * leftMax * rightMax;
        }
        return maxSum - minSum;
    }
}
