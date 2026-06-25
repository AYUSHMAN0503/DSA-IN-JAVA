//https://leetcode.com/problems/rotate-image/description/

public class rotateImage {
    public void rotate(int[][] matrix) {
        // tranpose: swap across the diagonal...
        for(int i =0; i< matrix.length; i++){
            for(int j =i; j<matrix[0].length; j++){ //During transpose, every pair (i,j) and (j,i) must be swapped once and only once.
                int temp = 0;
                temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        for(int i =0; i< matrix.length; i++){
            for(int j= 0; j< matrix.length/2; j++){ //Because each swap fixes two elements at once, so you only need to go halfway.
                int temp = 0;
                temp = matrix[i][j];
                matrix[i][j] = matrix[i][matrix.length-j-1];
                matrix[i][matrix.length-j-1] = temp;
            }
        }
    }
}