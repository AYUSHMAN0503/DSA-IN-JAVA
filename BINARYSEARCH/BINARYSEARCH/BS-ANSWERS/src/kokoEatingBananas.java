//https://leetcode.com/problems/koko-eating-bananas/
import java.util.*;
public class kokoEatingBananas {
    public int minEatingSpeed(int[] piles, int h) {
        int start = 1; //this is the min eating speed
        int end = findMax(piles);
        while (start<=end){
            int mid = start + (end-start)/2;
            long totalHours = calculateTotalHours(piles,mid);
            if(totalHours<=h){
                end = mid -1;
            } else{
                start = mid+1;
            }
        }
        return start;
    }
    private long calculateTotalHours(int[] piles, int hourly) {
        long totalH = 0;
        int n = piles.length;
        for (int i = 0; i < n; i++) {
//            totalH += Math.ceil((double)(piles[i]) / (double)(hourly));
            //In Java, Math.ceil() is a static method belonging to the Math class that is used to round a double value up to the nearest integer
            totalH+=(piles[i] + hourly - 1L)/ hourly;
        }
        return (long)totalH;
    }
    private int findMax(int[] piles) {
        int min = Integer.MIN_VALUE;
        int n = piles.length;
        //finds max element
        for (int i = 0; i < n; i++) {
            min = Math.max(min, piles[i]);
        }
        return min;
    }

    public static void main(String[] args) {
        int[] piles = {30,11,23,4,20};
        int h =6;
        kokoEatingBananas koko = new kokoEatingBananas();
        System.out.println(koko.minEatingSpeed(piles, h));
    }
}
