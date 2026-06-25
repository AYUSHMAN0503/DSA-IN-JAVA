// O n log n
public class timesRotated {
    public int rotated(int[] nums){
        int start = 0;
        int end = nums.length-1;
        while(start<end){
            int mid = start + (end-start)/2;
            if(nums[mid]>nums[end]){
                start = mid+1;
            } else{
                end=mid;
            }
        }
        return start;
    }

    public static void main(String[] args) {
        int[] nums = {3,4,5,0,1,2};
        timesRotated ro = new timesRotated();
        System.out.println(ro.rotated(nums));
    }
}
