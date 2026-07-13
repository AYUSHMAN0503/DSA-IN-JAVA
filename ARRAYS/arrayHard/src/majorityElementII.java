// https://leetcode.com/problems/majority-element-ii/

import java.util.*;
public class majorityElementII {
    public static List<Integer> majorityElement(int[] nums) {
        int candidate1 = 0;
        int candidate2 = 0;
         int count1 = 0;
         int count2 = 0;
        //s1 : find candidates : it basically finds 2 the eligible candidates
         for(int num: nums){
             if(num == candidate1){
                 count1++;
             } else if(num == candidate2){
                 count2++;
             } else if(count1 == 0){
                 candidate1 = num;
                 count1 = 1;
             } else if(count2 == 0){
                 candidate2 = num;
                 count2 = 1;
             } else{
                 count1 --;
                 count2--;
             }
         }
         //s2: verify candidates : isme actual verification hoti hai ki kon actually mai >n/3 times se jyada appear hua hai
         count1 =0;
         count2 = 0;
         for (int num: nums){
             if (num == candidate1) count1++;
             else if (num == candidate2) count2++;
         }
         List<Integer> result = new ArrayList<>();
         int threshold = nums.length/3;
         if(count1 > threshold) result.add(candidate1);
         if (count2> threshold) result.add(candidate2);
        return result;
    }

    public static void main(String[] args) {
        int[] nums = {6,6,5,5,4};
        List<Integer> result = majorityElement(nums);
        System.out.println(result);
    }
}
