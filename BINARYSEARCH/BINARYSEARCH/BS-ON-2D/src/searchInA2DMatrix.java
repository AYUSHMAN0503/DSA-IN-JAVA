public class searchInA2DMatrix {
    public boolean searchMatrix(int[][] matrix, int target) {
        //rows
        int n = matrix.length;
        int m = matrix[0].length; // col
        int low = 0;
        int high = n*m-1;
        while(low<=high){
            //calc middle index
            int mid = low + (high-low)/2;
            //map 2d to 1d
            int row = (mid/m);
            int col = mid % m;

            if(matrix[row][col] == target){
                return true;
            } else if (matrix[row][col]>target){
                high = mid -1 ;
            } else low = mid+1;
        }
        return false;
    }
}
