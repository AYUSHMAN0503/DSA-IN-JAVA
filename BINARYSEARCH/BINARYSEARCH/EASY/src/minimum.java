//https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/description/


//O(n log n)
public class minimum {
    public int findMin(int[] nums){
        int start = 0;
        int end = nums.length-1;
        while(start<end){
            int mid = start + (end-start)/2;
            if(nums[mid]>nums[end]){
                start = mid+1;
            } else{
                end = mid;
            }
        }
        // ye single element k lie aur answer lautane k lie
        return nums[start];
    }

    public static void main(String[] args) {
        int[] nums = {5,6,7,8,0,1,2,3,4};
        minimum min = new minimum();
        System.out.println(min.findMin(nums));
    }
}
