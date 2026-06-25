//https://leetcode.com/problems/combination-sum/description/
//Time Complexity: O(2^t * k) where t is the target, k is the average length
import java.util.*;
public class combinationSum {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(0,candidates, target, new ArrayList<>(), result);
        return result;
    }
    private void backtrack(int index,int[] candidates, int target, List<Integer> temp, List<List<Integer>> result){
        //base case
        if(index == candidates.length){
            if(target == 0){
                result.add(new ArrayList<>(temp));
            }
            return;
        }

        if(candidates[index] <= target){
            temp.add(candidates[index]);
            backtrack(index+1, candidates, target - candidates[index], temp, result);
            temp.remove(temp.size() -1);
        }
        backtrack(index + 1, candidates, target, temp, result);

    }
}
