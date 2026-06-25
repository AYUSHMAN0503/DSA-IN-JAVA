//https://leetcode.com/problems/maximal-rectangle/

import java.util.Stack;
//O(rows*cols)

public class maximalRectangle {
    public int maximalRectanglee(char[][] matrix) {
        if(matrix == null || matrix.length == 0) return 0;

        int nRows = matrix.length;
        int nCols = matrix[0].length;

        int[] heights = new int[nCols];
        int maxArea = 0;

        for (int i = 0; i < nRows; i++) {
            for (int j = 0; j < nCols; j++) {
                //heights[j] = number of consecutive '1's ending at the CURRENT row
                //It does not store information about all rows simultaneously.
                //It only stores the vertical streak ending at that row.
                //So the meaning of heights changes every row.
                if(matrix[i][j] == '1'){
                    heights[j] += 1;
                } else heights[j] = 0;
            }
            int area = largestRectangleArea(heights);
            if(area<maxArea){
                maxArea = area;
            }
        }
        return  maxArea;
    }
    private int largestRectangleArea(int[] heights) {
        int n = heights.length;
        Stack<Integer> stack = new Stack<>();
        int[] leftSmall= new int[n];
        int[] rightSmall = new int[n];
        for (int i = 0; i < n; i++) {
            while(!stack.isEmpty() && heights[stack.peek()]>= heights[i]){
                stack.pop();
            }
            if(stack.isEmpty()) leftSmall[i] = 0;
            else leftSmall[i] = stack.peek()+1; //boundary
            stack.push(i);
        }
        stack.clear();
        //right smaller
        for (int i = n-1; i >=0 ; i--) {
            while(!stack.isEmpty() && heights[stack.peek()]>= heights[i]){
                stack.pop();
            }
            if(stack.empty()) rightSmall[i] = n-1;
            else rightSmall[i] = stack.peek()-1; //boudnary
            stack.push(i);
        }
        int maximum = 0; // particular element ka maximum nikalega
        for (int i = 0; i < n; i++) {
            maximum = Math.max(maximum, heights[i]*(rightSmall[i]-leftSmall[i]+1));
        }
        return maximum;
    }
}
