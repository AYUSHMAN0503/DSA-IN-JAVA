//https://leetcode.com/problems/largest-divisible-subset/
import java.util.*;
/*helper() decides what the best answer CAN be.
while loop figures out WHICH numbers actually make that answer.
 */
public class largestDiv {
    public List<Integer> largestDivisibleSubset(int[] nums){
        int n = nums.length;
        Arrays.sort(nums);
        int[][] dp = new int[n][n+1];
        for(int[] row:dp){
            Arrays.fill(row, -1);
        }
//        int maxLen = helper(0, -1, nums, dp);
        List<Integer> result = new ArrayList<>();
        int ind = 0;
        int prevInd = -1;
        while(ind<n){
            int notTake = helper(ind+1, prevInd, nums, dp);
            int take = -1;
            if(prevInd == -1 || nums[ind]%nums[prevInd] == 0){ // prevInd == -1 means there is no previous number!!!
                take = 1+ helper(ind+1, ind, nums, dp);
            }
            if(take>=notTake){
                result.add(nums[ind]);
                prevInd = ind;
            }
            ind++;
        }

        return result;
    }
    private int helper(int ind, int prevInd, int[] nums, int[][] dp){
        if(ind == nums.length){
            return 0;
        }
        if(dp[ind][prevInd+1] != -1){
            return dp[ind][prevInd+1];
        }
        int notTake = helper(ind+1, prevInd, nums, dp);
        int take = 0;
        if(prevInd == -1 || nums[ind]%nums[prevInd] == 0){
            take = 1+ helper(ind+1, ind, nums, dp);
        }
        return dp[ind][prevInd+1] = Math.max(take, notTake);
    }
    public List<Integer> largestDivisibleSubsetTabu(int[] nums) {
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