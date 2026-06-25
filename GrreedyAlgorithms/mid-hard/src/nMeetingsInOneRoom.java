//https://www.geeksforgeeks.org/problems/n-meetings-in-one-room-1587115620/1
import java.security.KeyPair;
import java.util.*;


import java.util.*;

import java.util.*;

public class nMeetingsInOneRoom {
    class Interval{
        int start;
        int end;
        Interval(int start, int end){
            this.start = start;
            this.end = end;
        }
    }
    public int maxMeetings(int[] start, int[] end){
        int n = start.length;
        if(n==0)return 0;
        Interval[] intervals = new Interval[n];
        for(int i = 0; i<n; i++){
            intervals[i] = new Interval(start[i], end[i]);
        }
        Arrays.sort(intervals, (a,b)-> a.end-b.end);
        int count = 1;
        int lastEnd = intervals[0].end;
        for(int i = 1; i<n; i++){
            if(intervals[i].start>lastEnd){
                count++;
                lastEnd = intervals[i].end;
            }
        }
        return count;
    }

    public static int maxMeetingsAlternateWay(int[] start, int[] end) {
        // Create a list of indices from 0 to n-1
        int n = start.length;
        Integer[] indices = new Integer[n];
        for (int i = 0; i < n; i++) indices[i] = i;

        // Sort indices based on end time
        Arrays.sort(indices, Comparator.comparingInt(a -> end[a]));

        int count = 1;
        int lastEnd = end[indices[0]];

        for (int i = 1; i < n; i++) {
            if (start[indices[i]] > lastEnd) {
                count++;
                lastEnd = end[indices[i]];
            }
        }

        return count;
    }

//

}
