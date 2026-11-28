//https://leetcode.com/problems/largest-rectangle-in-histogram/

import java.util.Stack;

public class largestRectInHistogram {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        Stack<Integer> stack = new Stack<>();
        int[] leftSmall= new int[n];
        int[] rightSmall = new int[n];
        for (int i = 0; i < n; i++) { // lse/pse
            while(!stack.isEmpty() && heights[stack.peek()]>= heights[i]){
                stack.pop();
            }
            if(stack.isEmpty()) {
                leftSmall[i] = 0;
            } else {
                leftSmall[i] = stack.peek()+1; //boundary
            }
            stack.push(i);
        }
        stack.clear();
        //rse/nse
        for (int i = n-1; i >=0 ; i--) {
            while(!stack.isEmpty() && heights[stack.peek()]>= heights[i]){
                stack.pop();
            }
            if(stack.empty()) {
                rightSmall[i] = n-1;
            } else {
                rightSmall[i] = stack.peek()-1; //boudnary
            }
            stack.push(i);
        }
        int maximum = 0; // particular element ka maximum nikalega
        for (int i = 0; i < n; i++) {
            maximum = Math.max(maximum, heights[i]*(rightSmall[i]-leftSmall[i]+1));
        }
        return maximum;
    }
}
