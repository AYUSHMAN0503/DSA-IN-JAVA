import java.util.HashMap;
import java.util.Map;

public class twoSum {
    public int[] twoSum(int[] nums, int target){
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>(); //(value, index)
        int[] result = new int[2];
        for (int i = 0; i < n; i++) {
            if(map.containsKey(target - nums[i])){
                result[1] = i;
                result[0] = map.get(target-nums[i]);
                return result;
            }
            map.put(nums[i] , i);
        }
        return result;
    }
}
//brute solution
class Brute {
    public int[] twoSum(int[] nums, int target) {
        int[] res = new int[2];
        int n = nums.length;
        for(int i =0; i<n; i++){
            for(int j =i+1; j<n; j++){
                if(nums[i] + nums[j] == target){
                    return new int[]{i,j};
                }
            }
        }
        return res;
    }
}