//https://leetcode.com/problems/count-number-of-nice-subarrays/description/

public class bsWithSum {
    //exactly(goal) = atmost(goal) - atmost(goal-1)
    private int atMost(int[] nums, int goal){
        if(goal<0) return 0;

        int left = 0,sum=0, count=0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            //shrink window
            while(sum> goal){
                sum-= nums[left];
                left++;
            }
            count += (right-left+1); //valid subarrays ka count which are less than or eqqual to goal
        }
        return count;
    }
    public int numSubarrayWithSum(int[] nums, int goal){
        //at most calculates less than or equal to goal, but we need exactly equal to goal, that is why we do this
        return atMost(nums,goal) - atMost(nums,goal-1);
    }

    public static void main(String[] args) {
        bsWithSum sol = new bsWithSum();
        int goal = 3;
        int[] nums = {1,1,2,1,1};
        System.out.println(sol.numSubarrayWithSum(nums,goal));

    }
}
