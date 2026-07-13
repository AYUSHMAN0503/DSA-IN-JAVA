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
// Why do we swap when num < 0?
// Multiplying by a negative number flips the sign:
//   Positive × Negative -> Negative
//   Negative × Negative -> Positive
// Therefore:
// - Previous currMax can become the new currMin.
// - Previous currMin can become the new currMax.
// Example:
// currMax = 10, currMin = -20, num = -3
// 10 × (-3)  = -30  (becomes minimum)
// -20 × (-3) =  60  (becomes maximum)
// Hence, swap currMax and currMin before updating them.
