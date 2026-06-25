// https://leetcode.com/problems/missing-number/description/

public class missingNumber {
    public int missNumber(int[] nums){
        int n = nums.length;
        int expectedSum = n *(n+1)/2;
        int actualSum = 0;

        for (int i = 0; i < nums.length; i++) {
            actualSum = actualSum + nums[i];
        }

        return expectedSum - actualSum;


    }

    public static void main(String[] args) {
        int[] nums = {5,2,0,1,4};
        missingNumber sol = new missingNumber();
        int missing = sol.missNumber(nums);
        System.out.println(missing);
    }
}
