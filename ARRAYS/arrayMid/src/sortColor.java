import java.util.Arrays;

public class sortColor {
    public void sortColors(int[] nums){
        int low = 0;
        int mid = 0;
        int high = nums.length-1;

        while(mid <= high){
            if(nums[mid] == 0){
                int temp = nums[low];
                nums[low] = nums[mid];
                nums[mid] = temp;

                low++;
                mid++;
            } else if( nums[mid] == 2){
                int temp = nums[mid];
                nums[mid] =nums[high];
                nums[high] = temp;

                high --;
                // not swapping mid because the mid element still needs to get checked..

            } else{
                mid++;
            }
        }
    }

    public static void main(String[] args) {
        int[] nums = {2,1,0,0,1,2};
        sortColor solution = new sortColor();
        solution.sortColors(nums);
        System.out.println(Arrays.toString(nums));
    }
}