//https://leetcode.com/problems/non-overlapping-intervals/

import java.util.Arrays;
import java.util.Comparator;

public class nonOverlapIntervals {
    public int eraseOverlapIntervals(int [][] intervals){
        int n = intervals.length;
        if(n==0) return 0;
        Arrays.sort(intervals, (a,b)->a[1] - b[1]);
        int count = 1;
        int lastEnd = intervals[0][1];
        for(int i =1; i<n; i++){
            if(intervals[i][0] >= lastEnd){
                count++; //count in counting how many intervals we can keep!!!!!
                lastEnd = intervals[i][1];
            }
        }
        return n-count;
        /*intervals to remove = total intervals - intervals kept
                    = n - count*/
    }
}
