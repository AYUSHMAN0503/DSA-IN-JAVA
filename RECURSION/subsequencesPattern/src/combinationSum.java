//https://leetcode.com/problems/combination-sum/description/
//Time Complexity: O(2^t * k) where t is the target, k is the average length
import java.util.*;

class combinationSum {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        recursion(0, candidates, target, new ArrayList<>(), result);
        return result;
    }
    private void recursion(int index, int[] candidates, int target,
                           List<Integer> current,
                           List<List<Integer>> result) {
        // Base Case
        if (index == candidates.length) {
            if (target == 0) {
                result.add(new ArrayList<>(current));
            }
            return;
        }
        // Pick
        if (candidates[index] <= target) {
            current.add(candidates[index]);
            recursion(index, candidates, target - candidates[index], current, result);
            current.remove(current.size() - 1); // Backtrack
        }
        // Not Pick
        recursion(index + 1, candidates, target, current, result);
    }
}