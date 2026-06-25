//https://leetcode.com/problems/subsets-ii/description/
import java.util.*;
//O(n*2n): Each recursive call may add a new subset (via new ArrayList<>(temp)), which takes up to O(n) time to copy.
public class subsetsII {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(0, nums, new ArrayList<>(), result);
        return result;
    }
    private void backtrack(int index, int[]nums, List<Integer> temp, List<List<Integer>> result){
        result.add(new ArrayList<>(temp));
        for (int i = index; i < nums.length; i++) {
            if(i>index && nums[i] == nums[i-1])continue;
            temp.add(nums[i]);
            backtrack(i+1, nums,temp, result);
            temp.remove(temp.size()-1);
        }
    }
}