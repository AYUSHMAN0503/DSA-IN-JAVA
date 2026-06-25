//https://leetcode.com/problems/majority-element/submissions/1622311366/

import java.util.HashMap;
import java.util.Map;

public class majorityElement {
    public int majorityElement1(int[] nums) {
        int n = nums.length;
        int cnt = 0; // count
        int el = 0; // Element

        for (int i = 0; i < n; i++) {
            if (cnt == 0) {
                cnt = 1;
                el = nums[i];
            } else if (el == nums[i]) cnt++;
            else cnt--;
        }

        //checking if the stored element
        // is the majority element:
        int cnt1 = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] == el) cnt1++;
        }

        if (cnt1 > (n / 2)) return el;
        return -1;

    }
    public int majorityElementHashMap(int[] nums){
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);

            if(map.get(nums[i])>n/2){
                return nums[i];
            }
        }
        return -1;
    }
}
