import java.util.*;
import java.util.Collections;
import java.util.PriorityQueue;

public class taskScheduler {
    public int leastInterval(char[] tasks, int n) {
        // s1: count freq
        int[] freq = new int[26];
        for (int i = 0; i < tasks.length; i++) {
            freq[tasks[i] - 'A']++;
        }
        //s2:priority queue
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int i = 0; i < 26; i++) {
            if(freq[i]>0){
                maxHeap.offer(freq[i]);
            }
        }
        int time = 0; //intervals
        //s3: process tasks in n+1 length cycles
        while(!maxHeap.isEmpty()){
            List<Integer> temp = new ArrayList<>();
            int taskExec = 0;

            for (int i = 0; i <= n ; i++) {
                if(!maxHeap.isEmpty()){
                    int count = maxHeap.poll();
                    if(count>1){
                        temp.add(count-1);
                    }
                    taskExec++; //How many actual tasks were executed in the current cycle.
                }
            }
            // Push remaining tasks back into heap
            for (int i = 0; i < temp.size(); i++) {
                maxHeap.offer(temp.get(i));
            }
            if (maxHeap.isEmpty()) {
                time += taskExec; // last cycle, no idle needed
            } else {
                time += (n + 1); // full cycle with idle slots
            }
        }
        return time;
    }
}
/*Why n+1?

If cooldown = n,
after executing a task we need n intervals before executing it again.
Example: n = 2
A _ _ A
Block size = 3 = n+1

Therefore, tasks are processed in cycles of length (n+1). Within one cycle, the same task cannot appear twice. */