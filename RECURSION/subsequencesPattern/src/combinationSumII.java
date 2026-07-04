//https://leetcode.com/problems/combination-sum-ii/
/*| Metric              | Complexity       |
        | ------------------- | ---------------- |
        | Time                | O(2ⁿ) worst case |
        | Space (recursion)   | O(n)             |
        | Space (result list) | O(k × m)         |
*/

import java.util.ArrayList;
import java.util.*;

public class combinationSumII {
    public List<List<Integer>> combinationSum2(int[] candidates, int target){
        List<List<Integer>> result = new ArrayList<>();
        // since isme duplicates nii hai we need to sort..
        Arrays.sort(candidates);
        backtrack(0,candidates, target, new ArrayList<>(), result);
        return result;
    }
    private void backtrack(int index, int[] candidates, int target, List<Integer> temp, List<List<Integer>> result){
        if(target == 0) {
            result.add(new ArrayList<>(temp));
            return;
        }
        if(index == candidates.length){
            return;
        }
        //pick case
        if(candidates[index] <= target){
            temp.add(candidates[index]);
            backtrack(index+1, candidates, target- candidates[index], temp, result);
            temp.remove((temp.size()-1));
        }
        //skip duplicates
        int next = index +1;
        while(next<candidates.length && candidates[next]== candidates[index]){
            next++;
        }
        //non pick case
        backtrack(next, candidates, target, temp, result);
    }

}
