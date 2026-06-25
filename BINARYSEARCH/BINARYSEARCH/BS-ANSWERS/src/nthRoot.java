//https://www.geeksforgeeks.org/problems/find-nth-root-of-m5843/1

public class nthRoot {
    public int nthRoot(int n, int m) {
        if (m == 0) return 0;

        // If n is 1, the answer is m itself
        if (n == 1) return m;

        int low = 1; int high = m;
        while(low<= high){
            int mid = low + (high-low)/2;
            long ans = 1;
            for (int i = 0; i < n; i++) {
                ans*= mid;
                if(ans>m) break;
            }
            if(ans == m) return mid;
            if(ans>m){
                high = mid-1;
            }
            if(ans<m){
                low = mid+1;
            }
        }
        return -1;

    }
}
