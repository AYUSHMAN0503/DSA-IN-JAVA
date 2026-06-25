//https://leetcode.com/problems/rotate-array/

import java.util.Arrays;

/*[ A | B ]
A = first (n - k) elements
B = last k elements

Result should be:
[ B | A ]
*/

public class RotateArray {
    public static void reverse(int[] nums, int i, int j){
        int li = i;
        int ri = j;

        while(li<ri){
            int temp = nums[li];
            nums[li] = nums[ri];
            nums[ri] = temp;

            li++;
            ri--;
        }
    }
    public static void rotate(int[] nums, int k){
        //A B
        //↓
        //rev(A) rev(B)
        //↓
        //rev(rev(A) rev(B)) = B A
        k = k % nums.length;
        if(k<0){
            k+=nums.length;
        }
        reverse(nums, 0, nums.length-k-1);
        reverse(nums, nums.length-k, nums.length-1);
        reverse(nums, 0, nums.length-1);
    }
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5,6,7};
        int k = 3;
        rotate(nums, k);
        {
            System.out.print(Arrays.toString(nums));
        }
    }
}
