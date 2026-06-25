//https://leetcode.com/problems/combination-sum-iii/
import java.util.*;
/*most, you're choosing k elements from 9 numbers, so roughly C(9, k) combinations

Each call adds/removes elements in O(1) time, and copying each valid list is O(k)

➡️ Time Complexity ≈ O(C(9, k) × k)
➡️ Space ≈ O(C(9, k) × k) (for storing results) + O(k) recursion stack*/
public class comboSumIII {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> result = new ArrayList<>();
        int[] validNums = {1,2,3,4,5,6,7,8,9};
        backtrack(0, validNums, k, n, new ArrayList<>(), result);
        return result;
    }
    private void backtrack(int index, int[] validNums, int k, int n, List<Integer> temp, List<List<Integer>> result){
        if(n==0 && temp.size() == k){
            result.add(new ArrayList<>(temp));
            return;
        }
        for (int i = index; i < validNums.length; i++) {
            if(validNums[i]> n) break;
            temp.add(validNums[i]);
            backtrack(i+1, validNums, k-1,n-validNums[i], temp, result);
            temp.remove(temp.size()-1);
        }
    }
}
