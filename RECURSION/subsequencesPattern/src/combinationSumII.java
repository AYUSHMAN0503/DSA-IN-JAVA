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
    private void backtrack( int start, int[] candidates, int target, List<Integer> temp, List<List<Integer>> result){
        if(target == 0) {
            result.add(new ArrayList<>(temp));
            return;
        }
        for (int i = start; i < candidates.length; i++) {
            if(i>start && candidates[i] == candidates[i-1]) continue;
            if(candidates[i]>target) break;
            temp.add(candidates[i]);
            backtrack(i+1, candidates, target - candidates[i], temp, result);
            temp.remove(temp.size() -1);
        }
    }

}
