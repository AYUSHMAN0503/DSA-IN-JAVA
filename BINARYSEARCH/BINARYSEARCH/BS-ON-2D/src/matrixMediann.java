public class matrixMediann {
    public int median(int[][] mat) {
        int n = mat.length;        // number of rows
        int m = mat[0].length;     // number of columns

        // Initialize search range for the median value
        // Minimum possible value is the smallest first element of any row
        // Maximum possible value is the largest last element of any row
        int low = mat[0][0];
        int high = mat[0][m - 1];

        // Update low and high by scanning first and last elements of each row
        for (int i = 1; i < n; i++) {
            low = Math.min(low, mat[i][0]);
            high = Math.max(high, mat[i][m - 1]);
        }

        // Required count of elements to reach the median
        // This represents the position of the median in a sorted array
        int required = (n * m + 1) / 2;

        // Binary search on the value range [low, high]
        while (low < high) {
            int mid = low + (high - low) / 2; // candidate median value
            int count = 0;                    // count of elements <= mid
            // Count how many elements in the matrix are <= mid
            for (int i = 0; i < n; i++) {
                count += blackbox(mat[i], mid);
            }
            // If there are fewer elements than required,
            // median must be greater than mid
            if (count < required) {
                low = mid + 1;
            }
            // Otherwise, mid could be the median or something smaller
            else {
                high = mid;
            }
        }
        // When low == high, it points to the median value
        return low;
    }

    // Helper function to count elements <= mid in a sorted row
    int blackbox(int[] row, int mid) {
        int low = 0;
        int high = row.length; // high is exclusive
        // Binary search to find first index where element > mid
        while (low < high) {
            int m = low + (high - low) / 2;
            // If current element is <= mid,
            // move right to find more such elements
            if (row[m] <= mid) {
                low = m + 1;
            }
            // Otherwise, move left
            else {
                high = m;
            }
        }
        // low ends up being the count of elements <= mid
        return low;
    }

}
