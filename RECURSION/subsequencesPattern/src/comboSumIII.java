//https://leetcode.com/problems/combination-sum-iii/
import java.util.*;
/*most, you're choosing k elements from 9 numbers, so roughly C(9, k) combinations
Each call adds/removes elements in O(1) time, and copying each valid list is O(k)
➡️ Time Complexity ≈ O(C(9, k) × k)
➡️ Space ≈ O(C(9, k) × k) (for storing results) + O(k) recursion stack*/
public class comboSumIII {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(1, k, n, new ArrayList<>(), result);
        return result;
    }
    private void backtrack(int num, int k, int target, List<Integer> temp, List<List<Integer>> result){
        if(target == 0 && temp.size() == k){
            result.add(new ArrayList<>(temp));
            return;
        }
        if(num>9 || target<0 || temp.size()>k){
            return;
        }
        temp.add(num);
        backtrack(num+1, k, target-num, temp, result);
        temp.remove(temp.size()-1);
        //not pick
        backtrack(num+1, k, target, temp, result);
    }
}
