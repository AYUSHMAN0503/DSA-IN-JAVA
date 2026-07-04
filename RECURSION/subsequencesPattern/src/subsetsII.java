//https://leetcode.com/problems/subsets-ii/description/
import java.util.*;
//O(n*2n): Each recursive call may add a new subset (via new ArrayList<>(temp)), which takes up to O(n) time to copy.
class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(0, nums, new ArrayList<>(), res);
        return res;
    }

    private void backtrack(int ind, int[] nums, List<Integer> temp, List<List<Integer>> res) {
        if (ind == nums.length) {
            res.add(new ArrayList<>(temp));
            return;
        }

        // Pick
        temp.add(nums[ind]);
        backtrack(ind + 1, nums, temp, res);
        temp.remove(temp.size() - 1);

        // Skip duplicates
        int next = ind + 1;
        while (next < nums.length && nums[next] == nums[ind]) {
            next++;
        }

        // Not Pick
        backtrack(next, nums, temp, res);
    }
}