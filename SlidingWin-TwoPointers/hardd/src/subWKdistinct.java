//https://leetcode.com/problems/subarrays-with-k-different-integers/description/

import java.util.HashMap;
import java.util.Map;

public class subWKdistinct {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }

    private int atMost(int[] nums, int k) {
        int n = nums.length;
        Map<Integer, Integer> freq = new HashMap<>();
        int left = 0, res = 0;

        for (int right = 0; right < n; right++) {
            // add nums[right]
            freq.put(nums[right], freq.getOrDefault(nums[right], 0) + 1);

            while (freq.size() > k) {
                freq.put(nums[left], freq.get(nums[left]) - 1);
                if (freq.get(nums[left]) == 0) {
                    freq.remove(nums[left]);
                }
                left++;
            }

            res += (right - left + 1);
        }
        return res;
    }

//    public static void main(String[] args) {
//        Solution s = new Solution();
//        int[] nums = {1,2,1,2,3};
//        int k = 2;
//        System.out.println(s.subarraysWithKDistinct(nums, k)); // expected 7
//    }
}
