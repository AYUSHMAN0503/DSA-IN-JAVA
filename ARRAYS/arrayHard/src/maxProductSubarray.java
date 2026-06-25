//https://leetcode.com/problems/maximum-product-subarray/

public class maxProductSubarray {
    public int maxProduct(int[] nums){
        int n = nums.length;
        int maxProd = nums[0];
        int currMax = nums[0];
        int currMin = nums[0];

        for (int i = 1; i < n; i++) {
            int num = nums[i];

            if(num<0) { // num is negative swap currmax and currmin
                int temp = currMax;
                currMax = currMin;
                currMin = temp;
            }

            currMax = Math.max(num, currMax * num);
            currMin = Math.min(num, currMin * num);

            maxProd = Math.max(maxProd, currMax);
        }
        return maxProd;
    }
}
