import java.util.ArrayList;
import java.util.List;

public class maxSubarrayPrintKadane {
    public List<Integer> maxSubArray(int[] nums){
        int maxi = Integer.MIN_VALUE;
        int sum = 0;
        int start = 0;
        int end = 0;
        int tempStart = 0;
        for(int i =0; i<nums.length; i++){
            if(sum == 0){
                tempStart = i;
            }
            sum += nums[i];
            if(sum> maxi){
                maxi = sum;
                start = tempStart;
                end = i;
            }
            if(sum<0) {
                sum = 0;
            }
        }
        List<Integer> ans = new ArrayList<>();
        for(int i = start; i<=end; i++){
            ans.add(nums[i]);
        }
        return ans;
    }

    public static void main(String[] args) {
        maxSubarrayPrintKadane sol = new maxSubarrayPrintKadane();
        int[] nums = {1,-2,3,4,5,6,-10,-15,98,99,22};
        System.out.println(sol.maxSubArray(nums));
    }
}
