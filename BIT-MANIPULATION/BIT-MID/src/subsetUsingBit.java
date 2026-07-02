//https://chatgpt.com/c/68b0b53f-8d98-8327-8ffd-89d7e1190837

import java.util.ArrayList;
import java.util.List;

public class  subsetUsingBit {
    public List<List<Integer>> subsets(int[] nums){
        int n = nums.length;
        List<List<Integer>> result = new ArrayList<>();
        int total = 1<<n; // 2 power n subsets

        for (int mask = 0; mask < total; mask++) {
            List<Integer> subset = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                // if bit is set then choose it
                if((mask & (1<<j))!=0){
                    subset.add(nums[j]);
                }
            }
            result.add(subset);
        }
        return result;
    }

    public static void main(String[] args) {
        subsetUsingBit sol = new subsetUsingBit();
        int[] nums = {1,2,3};
        System.out.println(sol.subsets(nums));
    }
}
