//https://leetcode.com/problems/sum-of-subarray-minimums/

import java.util.Stack;

public class sumSubMin {
    public int sumSubArrayMins(int[] arr){
        int n = arr.length;
        int[] NSL = new int[n];
        int[] NSR = new int[n];
        Stack<Integer> st = new Stack<>();
        //nsl - next smaller to left
        for (int i = 0; i < n; i++) {
            while(!st.isEmpty() && arr[st.peek()]>arr[i]){
                st.pop();
            }
            NSL[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        st.clear(); //clear for reuse
        //nsr - next smaller to right
        for (int i = n-1; i>=0 ; i--) {
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]){
                st.pop();
            }
            NSR[i] = st.isEmpty()? n: st.peek();
            st.push(i);
        }
        // sum
        long sum = 0;
        int MOD = 1_000_000_007;
        for (int i = 0; i < n; i++) {
            long left = i-NSL[i];
            long right = NSR[i] - i;
            long contribution = (arr[i] * left % MOD) * right % MOD;
            sum = (sum + contribution )%MOD;
        }
        return (int)sum;
    }
}
