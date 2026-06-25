public class rowMaxOnes {
    public int rowWithMax1s(int arr[][]) {
        int n = arr.length;
        int m = arr[0].length;
        int maxOnes = 0;
        int index = -1;
        for (int i = 0; i < n; i++) {
            int OneInd = lowerBound(arr[i], m,0);
            int numberOfOnes = m - OneInd;

            if(numberOfOnes > maxOnes){
                maxOnes = numberOfOnes;
                index = i;
            }
        }
        return index;
    }
    public int lowerBound(int[] arr, int n, int x){
        int low = 0, high = n-1;
        int ans = n;
        while(low<=high){
            int mid = low + (high-low)/2;
            if(arr[mid]>x){
                ans = mid;
                high = mid-1;
            }else{
                low = mid+1;
            }
        }
        return ans;
    }
}
