//https://leetcode.com/problems/course-schedule/

import java.util.ArrayList;
import java.util.*;

public class courseSchedule {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        //inDegree array
        int[] inDegree = new int[numCourses];

        // build graph
        for(int [] p: prerequisites){
            int course = p[0];
            int prereq = p[1];
            adj.get(prereq).add(course); //To take course, you must first take prereq.
            inDegree[course]++;
        }

        // push courses with no prereq into queue
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if(inDegree[i] == 0){
                q.offer(i);
            }
        }
        int count = 0; // no of courses processed!!

        //Kahn
        while(!q.isEmpty()){
            int curr = q.poll();
            count++;

            //reduce indegree of neighbours

            for (int next: adj.get(curr)){
                inDegree[next]--;
                if(inDegree[next] == 0){
                    q.add(next);
                }
            }
        }
        return count == numCourses;
    }
}
