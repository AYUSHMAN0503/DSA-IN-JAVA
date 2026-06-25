// https://leetcode.com/problems/move-zeroes/description/

import java.util.Arrays;

public class moveZeroes {
    public static void move(int[] nums){
        if(nums == null || nums.length == 0){
            return;
        }
        int cur = 0; // ye 0 index 0 hai
        for (int i = 0; i < nums.length; ++i) {
            if(nums[i] != 0){
                int temp = nums[cur];
                nums[cur] = nums[i];
                nums[i] = temp;
                cur++;
            }
        }
    }

    public static void main(String[] args) {
        int[] nums = {5,6,0,4,2,0,1};
        move(nums);
        System.out.println(Arrays.toString(nums));
    }
}
