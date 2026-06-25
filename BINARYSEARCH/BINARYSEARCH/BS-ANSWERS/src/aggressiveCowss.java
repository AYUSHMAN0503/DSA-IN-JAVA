//https://www.geeksforgeeks.org/problems/aggressive-cows/1

import java.util.Arrays;

public class aggressiveCowss {
    //    // Function to check if we can place all cows with at least 'd' distance
    public boolean canWePlace(int[] stalls, int cows, int d){
        //place cow at first stall
        int cnt = 1;
        int lastPos = stalls[0];
        for(int i =1; i<stalls.length; i++){
            if(stalls[i]- lastPos>=d){ //checks: Can I place all k cows such that the minimum distance between every pair of cows is at least d?
                cnt++;
                lastPos = stalls[i];
            }
            //if all cows are successfully placed
            if(cnt>=cows) return true;
        }
        return false;
    }
    public int aggressiveCows(int[] stalls, int k) {
        Arrays.sort(stalls);
        int low = 1;
        int high = stalls[stalls.length - 1] - stalls[0]; //The maximum possible distance between any two cows is:
        int ans = 0;
        while(low<=high){
            int mid = low + (high-low)/2;
            if(canWePlace(stalls, k, mid)){
                ans = mid;
                low = mid+1; // try to find a bigger distance
            } else {
                high = mid - 1;
            }
        }
        return ans;

    }
}
