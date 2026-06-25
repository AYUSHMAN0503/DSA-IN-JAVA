//https://leetcode.com/problems/maximal-rectangle/description/

import java.util.*;

public class maxRect {
    private int largestRectangleArea(int[] heights) {
        int n = heights.length;
        Stack<Integer> stack = new Stack<>();
        int[] leftSmall = new int[n];
        int[] rightSmall = new int[n];

        // Left smaller
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
                stack.pop();
            }
            if (stack.isEmpty()) leftSmall[i] = 0;
            else leftSmall[i] = stack.peek() + 1;  // boundary
            stack.push(i);
        }

        stack.clear();

        // Right smaller
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
                stack.pop();
            }
            if (stack.isEmpty()) rightSmall[i] = n - 1;
            else rightSmall[i] = stack.peek() - 1;  // boundary
            stack.push(i);
        }

        int maximum = 0;
        for (int i = 0; i < n; i++) {
            maximum = Math.max(maximum, heights[i] * (rightSmall[i] - leftSmall[i] + 1));
        }
        return maximum;
    }

    public int maximalRectangle(char[][] matrix) {
        if (matrix == null || matrix.length == 0) return 0;
        int rows = matrix.length, cols = matrix[0].length;
        int[] heights = new int[cols];
        int maxArea = 0;

        // Build histogram row by row
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] == '1') {
                    heights[j] += 1;
                } else {
                    heights[j] = 0;
                }
            }
            // Compute largest rectangle for current histogram
            maxArea = Math.max(maxArea, largestRectangleArea(heights));
        }
        return maxArea;
    }
}
