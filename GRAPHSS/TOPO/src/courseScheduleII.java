//https://leetcode.com/problems/course-schedule-ii/

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class courseScheduleII {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        int[] inDegree = new int[numCourses];

        // build graph
        for(int [] p: prerequisites){
            int course = p[0];
            int prereq = p[1];
            adj.get(prereq).add(course); //To take course, you must first take prereq.
            inDegree[course]++;
        }

        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if(inDegree[i] == 0){
                q.add(i);
            }
        }
        int[] topo = new int[numCourses];
        int i = 0;
        //kahn
        while(!q.isEmpty()){
            int node = q.peek();
            q.remove();
            topo[i++] = node;
            for(int it: adj.get(node)){
                inDegree[it]--;
                if(inDegree[it] == 0){
                    q.add(it);
                }
            }
        }
        // if not all courses processed -> cycle -> return empty
        if(i != numCourses) return new int[0];
        return topo;
    }
}
