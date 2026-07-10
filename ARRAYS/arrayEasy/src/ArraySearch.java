//https://www.geeksforgeeks.org/problems/search-an-element-in-an-array-1587115621/1

public class ArraySearch {
    public int search(int[] arr, int x) {
        int n = arr.length;
        int ans = -1;
        for(int i =0; i<n; i++){
            if(arr[i] == x){
                ans = i;
                break; // because the question asks the first instance in which the index matches the x.
            }
        }
        return ans;
    }
}
