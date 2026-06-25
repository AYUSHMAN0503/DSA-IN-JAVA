//https://leetcode.com/problems/subarray-sum-equals-k/description/

import java.util.*;

public class subarraySum {
    public int subArraySum(int[] nums, int k){
        Map<Integer, Integer> map = new HashMap<>(); //sum,count
        map.put(0,1);

        int sum = 0;
        int count = 0;
        for(int num: nums){
            sum+=num;

            if(map.containsKey(sum-k)){
                count += map.get(sum - k); // kyuki count 1 se jyada bhi ho skta hai isiliye count ++ na krke ye kia.
            }
            map.put(sum, map.getOrDefault(sum,0) + 1);
        }
        return count;
    }
    public int counSum(int[] nums, int k){
        int sum =0;
        int cnt = 0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0,1);
        for(int num: nums){

            if(map.containsKey(sum-k)){
                cnt+=map.get(sum-k);
            }
            map.put(sum, map.getOrDefault(sum,0)+1);
        }
        return cnt;
    }
}
