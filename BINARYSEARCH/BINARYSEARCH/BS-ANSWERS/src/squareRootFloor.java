//https://www.geeksforgeeks.org/problems/square-root/1

public class squareRootFloor {
    int floorSqrt(int n) {
        if(n<2) return n;
        int low = 1;
        int high = n/2, ans = 0;
        while(low<=high){
            int mid = low + (high-low)/2;
            if(mid*mid<= n){
                ans = mid;
                low = mid+1;
            } else{
                high = mid-1;
            }
        }
        return ans;
    }
}
