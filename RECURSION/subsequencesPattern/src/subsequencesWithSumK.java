public class subsequencesWithSumK {
    public int subseq(int[] arr, int k){
        int result = recursion(0, arr, 0, k);
        return result;
    }
    public int recursion(int index, int[] arr, int currSum, int k){
        if(index == arr.length){
            return currSum == k ?1:0;
        }
        int pick = recursion(index+1, arr, currSum+arr[index],k);
        int notPick = recursion(index+1, arr, currSum,k);
        return pick+notPick;
    }
}
