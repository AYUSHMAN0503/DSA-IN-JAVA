//https://leetcode.com/problems/largest-divisible-subset/
import java.util.*;

public class largestDiv {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        int[] dp = new int[n];
        int[] hash = new int[n];
        Arrays.fill(dp, 1);

        for(int i =0; i<n-1; i++){
            hash[i] = i;
            for(int prev = 0; prev<i; prev++){
                if(nums[i] % nums[prev] == 0 && 1+dp[prev] > dp[i]){
                    dp[i] = 1+ dp[prev];
                    hash[i] = prev;
                }
            }
        }
        //find index of max length subset
        int ans = -1;
        int lastIndex = -1;
        //We look for the index with the max dp value:
        /* | i | nums[i] | dp[i] | hash[i] | Explanation                |
            | - | -------- | ------ | -------- | -------------------------- |
            | 0 | 3        | 1      | 0        | Start of a sequence.       |
            | 1 | 10       | 2      | 0        | 3 → 10                     |
            | 2 | 2        | 1      | 2        | Start of its own sequence. |
            | 3 | 1        | 1      | 3        | Start of its own sequence. |
            | 4 | 20       | 3      | 1        | 3 → 10 → 20                |
        */
        for (int i = 0; i<n; i++){
            if(dp[i] > ans){
                ans = dp[i];
                lastIndex = i;
            }
        }
        List<Integer> res = new ArrayList<>();
        res.add(nums[lastIndex]);

        while(hash[lastIndex] != lastIndex){
            lastIndex = hash[lastIndex];
            res.add(nums[lastIndex]);
        }
        Collections.reverse(res);
        return res;

    }
}