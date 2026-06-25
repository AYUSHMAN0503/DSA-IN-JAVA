//https://leetcode.com/problems/find-the-smallest-divisor-given-a-threshold/description/
//O(log(max(arr[]))*N)
public class smallestDivisorThreshold {
    private int sumByDivisor(int[] nums, int divisor){
        int sum = 0;
        for (int num: nums){
            sum += (num+ divisor - 1) / divisor;
        }
        return sum;
    }
    public int smallestDivisor(int[] nums, int threshold){
        int start = 1; // divv by 0 not possible
        int end = 0;
        // max no find out kar idhar
        for(int num: nums){
            end = Math.max(end, num);
        }
        int answer = end; // kyuki agar sabse bade m hogya toh baki m bhi hojaega
        while(start<=end){
            int mid = start + (end-start)/2;
            int sum = sumByDivisor(nums, mid);

            if(sum<threshold){
                answer = mid;
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return answer;
    }

    public static void main(String[] args) {
        smallestDivisorThreshold sol = new smallestDivisorThreshold();
        int[] nums = {44,22,33,11,1};
        int threshold = 5;
        System.out.println(sol.smallestDivisor(nums, threshold));
    }
}
