public class maxConseqOnes {
    public int findMaxConsecutiveOnes(int[] nums){
        int maxi = 0;
        int counter = 0;
        for(int i = 0; i<nums.length; i++){
            if(nums[i] == 1){
                counter++;
            } else {
                counter = 0;
            }
            maxi = Math.max(counter, maxi);
        }
        return maxi;
    }

    public static void main(String[] args) {
        maxConseqOnes sol = new maxConseqOnes();
        int[] nums = {1,0,1,1,1,0,1,0,1,1,1,1};
        System.out.println(sol.findMaxConsecutiveOnes(nums));
    }

}
