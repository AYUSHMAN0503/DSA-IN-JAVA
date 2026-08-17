import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LISbinarySearch {
    public int lengthLISbs(int[] nums){
        int n  = nums.length;
        List<Integer> temp = new ArrayList<>();
        temp.add(nums[0]);
        for(int i =1; i<n; i++){
            if(nums[i]>temp.get(temp.size()-1)){
                temp.add(nums[i]);
            } else {
                int ind = lowerBound(temp, nums[i]);
                temp.set(ind, nums[i]);
            }
        }
        return temp.size();
    }
    // Finds the first index whose value >= target
    private int lowerBound(List<Integer> list, int target){
        int left = 0;
        int right = list.size()-1;
        while(left<right){
            int mid = left + (right-left)/2;
            if(list.get(mid)>=target){
                right = mid;
            } else {
                left = mid+1;
            }
        }
        return left;
    }
}
