//https://leetcode.com/problems/merge-intervals/description/

import java.util.ArrayList;
import java.util.*;

public class intervalsMerge {
    public  int[][] merge(int[][] intervals) {
        int n = intervals.length;
        //Sort intervals by start time
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        List<int[]> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int start = intervals[i][0];
            int end = intervals[i][1];
            // Skip if current interval is already merged
            if (!result.isEmpty() && end <= result.get(result.size() - 1)[1]) {
                continue;
            }
            // Merge overlapping intervals
            for (int j = i + 1; j < n; j++) {
                if (intervals[j][0] <= end) {
                    end = Math.max(end, intervals[j][1]);
                } else {
                    break;
                }
            }
            result.add(new int[]{start, end});
        }
        // Convert List<int[]> to int[][]
        return result.toArray(new int[result.size()][]);
    }
}
