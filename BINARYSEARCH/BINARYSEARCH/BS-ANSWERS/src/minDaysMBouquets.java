//https://leetcode.com/problems/minimum-number-of-days-to-make-m-bouquets/

public class minDaysMBouquets {
    public int minDays(int[] bloomDay, int m, int k) {
        long required = (long)m*k;
        if(required> bloomDay.length) return -1;
        int maxDay = bloomDay[0];
        int minDay = bloomDay[0];
        for(int i = 1; i<bloomDay.length; i++){
            minDay = Math.min(minDay, bloomDay[i]);
            maxDay = Math.max(maxDay, bloomDay[i]);
        }
        int low = minDay, high = maxDay, ans = -1;

        while(low<=high){
            int mid = low + (high-low)/2;
            if(isPossible(bloomDay, mid, m, k)){
                ans = mid;
                high = mid-1;
            } else{
                low = mid+1;
            }
        }
        return ans;

    }
    //check if we can make bouquets by any given day
    public static boolean isPossible(int[] bloomDay, int day, int m, int k){
        int bouquets = 0;
        int cnt = 0;

        for (int i = 0; i < bloomDay.length; i++) {
            if(bloomDay[i]<= day) {
                cnt++;
                if (cnt == k) {
                    bouquets++;
                    cnt = 0;
                }
            } else {
                cnt = 0;
            }
        }
        return bouquets >= m;
    }
}
