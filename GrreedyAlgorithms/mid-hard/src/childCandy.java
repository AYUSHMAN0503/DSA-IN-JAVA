//https://leetcode.com/problems/candy/description/

import java.util.*;
public class childCandy {
    //naive solution
    public int candyNaive(int[] ratings){
        int n = ratings.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, 1);
        Arrays.fill(right, 1);
        //check left neighbour
        for(int i =1; i<n; i++){
            if(ratings[i]> ratings[i-1]){
                left[i] = left[i-1]+1;
            }
        }
        //check right neighbour
        for(int i = n-2; i>=0; i--){
            if(ratings[i]>ratings[i+1]){
                right[i] = right[i+1]+1;
            }
        }
        int total = 0;
        for(int i =0; i<n; i++){
            total += Math.max(left[i], right[i]);
        }
        return total;
    }
    // optimal solution
    public int candy(int[] ratings) {
        int sub = 1;
        int i = 1;
        int n = ratings.length;
        while(i<n){
            if(ratings[i] == ratings[i-1]){
                sub = sub+1;
                i++;
                continue;
            }
            //upward slope
            int peak = 1;
            while(i<n && ratings[i]>ratings[i-1]){
                peak+=1;
                sub+=peak;
                i++;
            }
            //downward slope
            int down = 1;
            while(i<n && ratings[i]<ratings[i-1]){
                 sub+=down;
                i++;
                down++;
            }
            //If the descending slope is longer than the ascending slope,
            //the peak does not have enough candies to remain strictly greater than both sides.
            //Add (down - peak) extra candies to fix the peak.
            if(down>peak) sub+= down-peak;
        }
        return sub;
    }
}
