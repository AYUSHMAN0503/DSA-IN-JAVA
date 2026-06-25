//https://www.geeksforgeeks.org/problems/job-sequencing-problem-1587115620/1
import java.util.ArrayList;
import java.util.*;

public class jobSequenceProm {
    static class Job{
        int deadline, profit;
        Job(int deadline, int profit){
            this.deadline= deadline;
            this.profit =  profit;
        }
    }
    public ArrayList<Integer> jobSequencing(int[] deadline, int[] profit){
        int n = deadline.length;
        Job[] jobs = new Job[n];
        for(int i =0; i<n; i++){
            jobs[i] = new Job(deadline[i], profit[i]);
        }

        //sort the jobs by deadline(ascending)
        Arrays.sort(jobs,(a,b)->a.deadline-b.deadline);
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(Job job: jobs){
            pq.add(job.profit);
            if(pq.size()>job.deadline){
                pq.poll(); //removes the least profitable job
            }
        }

        int count = pq.size();
        int totalProfit =0;
        while(!pq.isEmpty()) totalProfit += pq.poll();

        return new ArrayList<>(Arrays.asList(count, totalProfit));
    }

    public ArrayList<Integer> jobSequencingAlternateWay(int[] deadline, int[] profit) {
        int n = deadline.length; // n is no of jobs
        ArrayList<Integer> ans = new ArrayList<>(Arrays.asList(0,0));
        //ans.get(0) = will hold no of jobs scheduled
        //ans.get(1) = will hold total profit
        List<int[]> jobs = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            jobs.add(new int[]{deadline[i], profit[i]});
        }
        jobs.sort(Comparator.comparingInt(a -> a[0])); // sort by deadline
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int i = 0; i < jobs.size(); i++) {
            int[] job = jobs.get(i);
            // job[0]= deadline, job[1]= profit p
            if(job[0] > pq.size()){
                pq.add(job[1]);
                /*If d(job[0]) > pq.size() there is "room" to add this job:
                Example: if d == 3 and you have scheduled only 2 jobs so far (pq.size() == 2), you can schedule one more job before or at time 3 → so add(p).*/
            } else if (!pq.isEmpty() && pq.peek() < job[1]){
                pq.poll();
                pq.add(job[1]);
                /*If d <= pq.size() there is no free slot left for this job under its deadline (we already have pq.size() jobs that must be completed at or before this d). But maybe this job has higher profit than the currently scheduled job with the lowest profit (pq.peek()). If so, remove the smallest profit job (pq.poll()) and insert this job (pq.add(job[1])) — this keeps the count of scheduled jobs the same but increases total profit.
                If it’s not more profitable, we skip this job (don't add it).*/
            }
        }
        while(!pq.isEmpty()){
            ans.set(1, ans.get(1) + pq.poll());
            //Why ans.get(1) + pq.poll()?
            //We want to accumulate total profit of scheduled jobs.
            //ans.get(1) = profit we have counted so far
            //pq.poll() = profit of the next scheduled job
            //Adding them gives new total profit so far
            ans.set(0, ans.get(0) + 1);
        }

        return ans;

    }
}
