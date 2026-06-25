//https://leetcode.com/problems/kth-missing-positive-number/submissions/1643438396/
// o(n+k) k is very small so ultimately its o(n) only.......

public class kthMissing {
    public int findKthPositive(int[] arr, int k){
        int low = 0, high = arr.length-1;
        //binary search loop
        while(low<=high){
            int mid = low + (high-low)/2;
            int missing = arr[mid] - (mid+1); // tells about how many missing number have disappeared before a certain index.
            if(missing<k){ // means missing is less than the kth missing number, hence we go higher
                low = mid+1;
            } else { // more missing than the kth hence we go lower
                high = mid-1;
            }
        }
        return k+high+1;
    }
}
