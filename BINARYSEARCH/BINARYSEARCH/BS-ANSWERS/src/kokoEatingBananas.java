//https://leetcode.com/problems/koko-eating-bananas/
import java.util.*;
public class kokoEatingBananas {
    public int minEatingSpeed(int[] piles, int h){
        int start = 1; // koko can eat 1 banana/hour
        int end = Integer.MIN_VALUE;
        for(int pile: piles){
            end = Math.max(end, pile); // never needs to eat faster than the laargest pile/hour
        }
        int ans = end;
        while(start<=end){
            int mid = start + (end-start)/2; // it is the speed which we are currently testing
            long totalHours = calculateTotalHours(piles, mid);
            if(totalHours<=h){
                ans = mid;
                end = mid-1;
            } else{
                start = mid+1;
            }
        }
        return ans;
    }
    private long calculateTotalHours(int[] piles, int hourly){ //calculates how many hours KOKO need to finish all piles if she eats mid bananas per hour..
        long totalH = 0;
        for(int piles: piles){
            totalH += (pile+hourly - 1L)/hourly;
        }
        return totalH;
    }

    public static void main(String[] args) {
        int[] piles = {30,11,23,4,20};
        int h =6;
        kokoEatingBananas koko = new kokoEatingBananas();
        System.out.println(koko.minEatingSpeed(piles, h));
    }
}
