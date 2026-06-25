//https://leetcode.com/problems/split-array-largest-sum/description/

public class splitArrayLargestSum {
    public int splitArray(int[] nums, int k) {
        int low = 0;
        int high = 0;
        for(int num: nums){
            high+=num;
            low = Math.max(low, num);
        }
        int ans = 0;
        while(low<= high){
            int mid = low + (high-low)/2;
            if(isPossible(nums,k,mid)){
                ans = mid;
                high = mid - 1;
            } else {
                low = mid+1;
            }
        }
        return ans;
    }
    public boolean isPossible(int[] nums, int k, int cap){
        int count = 1; //how many subarrays we have used so far
        int sum = 0; //sum of the current subarray
        //cap = maximum allowed in a subarray
        for(int num: nums){
            if(num>cap) return false;
            if(sum+num>cap){
                count++;
                sum = num;
            } else {
                sum+=num;
            }
            if(count>k) return false;
        }
        return true;
    }

}
