//https://www.geeksforgeeks.org/problems/shortest-job-first/1

import java.util.Arrays;

public class SJF {
    static int solve(int[] bt){
        int n = bt.length;
        Arrays.sort(bt);
        float waitTime = 0;
        int totalTime = 0;
        for (int i = 0; i < n; i++) {
            waitTime += totalTime;
            totalTime += bt[i];
        }
        return (int) waitTime/n;
    }
}
