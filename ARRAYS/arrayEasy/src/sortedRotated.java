//https://leetcode.com/problems/check-if-array-is-sorted-and-rotated/description/
//A sorted array rotated any number of times can have at most ONE place where the order decreases. A sorted array rotated any number of times
//👉 can have at most one inversion
//👉 more than one inversion means it’s not rotated-sorted
//That’s why count must not exceed 1.

public class sortedRotated {
   public boolean check(int [] nums){
       int count = 0;
       int n = nums.length;

       for(int i = 1; i < n; i++){
           if(nums[i]<nums[i-1]){
               count++;
           }
       }
       if(nums[n-1]>nums[0]){
           count++;
       }

       return count <= 1;

   }

   public boolean check2(int[] nums){
       int n = nums.length;
       int count = 0;
       for (int i = 0; i < n; i++) {
           if(nums[i]<nums[i-1]){
               count++;
           }
       }
       if(nums[n-1]>nums[0])count++;
       return count<=1;
   }

    public static void main(String[] args) {
        sortedRotated sol = new sortedRotated();

        int[] nums1 = {3,4,5,1,2};
        System.out.println("the answer is: " + sol.check(nums1));

        int[] nums2 = {2,1,3,4};
        System.out.println("the answer is: " + sol.check(nums2));

    }

}
