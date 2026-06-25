//https://www.geeksforgeeks.org/problems/allocate-minimum-number-of-pages0937/1

import java.util.Collections;

public class bookAllocation {
    public int findPages(int[] arr, int k) {
        int n = arr.length;
        if(k>n) return -1;
        int low = 0 , high = 0;
        // compute low = max book, high = sum of books
        for (int i = 0; i < n; i++) {
            low = Math.max(low, arr[i]);
            high += arr[i];
        }

        int ans = high;
        while(low<=high){
            int mid = low + (high-low)/2;
            int students = cntStuds(arr, mid);
            if (students <= k) {
                ans = mid;        // ✅ valid allocation
                high = mid - 1;   // try smaller max pages
            } else {
                low = mid + 1;    // ❌ too small, increase pages
            }
        }
        return ans;
    }
    public int cntStuds(int[]arr, int pages){
        int n = arr.length;
        int students = 1; //initially 1
        long pagesStudent =0;
        for (int i = 0; i < n; i++) {
            if(pagesStudent + arr[i]<=pages){
                pagesStudent+=arr[i]; // pages alloted to current student
            } else {
                students++;
                pagesStudent = arr[i]; // pages alloted to next student
            }
        }
        return students;
    }
}
