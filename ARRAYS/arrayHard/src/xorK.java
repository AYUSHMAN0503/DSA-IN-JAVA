//https://www.geeksforgeeks.org/problems/count-subarray-with-given-xor/1
import java.util.*;

public class xorK {
    public long subarrayXor(int[] arr, int k) {
        int n = arr.length;
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        int prefixXor = 0;
        int count = 0;
        for(int i = 0; i<n; i++){
            prefixXor ^= arr[i];
            int target = prefixXor ^ k;
            if(map.containsKey(target)){
                count += map.get(target);
            }
            map.put(prefixXor, map.getOrDefault(prefixXor,0)+1);
        }
        return count;
    }
}
