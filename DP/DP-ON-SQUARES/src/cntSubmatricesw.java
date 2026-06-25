//https://leetcode.com/problems/count-square-submatrices-with-all-ones/

public class cntSubmatricesw {
    public int countSquares(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] dp = new int[rows][cols];

        int totalSquares = 0;

        //fill dp
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if(matrix[i][j] == 1) {
                    if(i == 0 || j ==0){
                        dp[i][j] = 1; // first row col only forms 1*1 square
                    } else{
                        dp[i][j] = 1 + Math.min(dp[i-1][j], Math.min(dp[i][j-1], dp[i-1][j-1]));
                    }
                    totalSquares += dp[i][j];
                }
            }
        }
        return totalSquares;
    }
    public int countSquaresSO(int[][] matrix){
        int rows = matrix.length;
        int cols = matrix[0].length;
        int [] prev = new int[cols];
        int[] curr = new int[cols];

        int totalSquares = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] == 1) {
                    if (i == 0 || j == 0) {
                        curr[j] = 1; // base case: first row/col
                    } else {
                        curr[j] = 1 + Math.min(prev[j], Math.min(curr[j-1], prev[j-1]));
                    }
                    totalSquares += curr[j];
                } else {
                    curr[j] = 0;
                }
            }
            // move current row to previous for next iteration
            prev = curr.clone();
        }
        return totalSquares;
    }
}

