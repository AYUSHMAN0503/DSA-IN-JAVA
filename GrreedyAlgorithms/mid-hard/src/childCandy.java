//https://leetcode.com/problems/candy/description/

public class childCandy {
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
