//https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/description/

//O(n * log(sum - max))
public class  capacityToShip {
    private int daysRequired(int[] weights, int capacity){
        int days = 1; // starting with day1
        int currentLoad = 0;

        for (int weight: weights){
            if(currentLoad+weight>capacity){
                days++;
                currentLoad = 0;
            }
            currentLoad += weight;
        }
        return days;

    }
    public int shipWithinDays(int[] weights, int days){
        int start = 0;
        int end = 0;
        for (int weight: weights){
            start = Math.max(start, weight);
            end += weight;
        }
        int answer = end;
        while(start<=end){
            int mid = start + (end-start)/2;
            int d = daysRequired(weights, mid);
            if(d<=days){
                answer = mid;
                end = mid-1;
            } else{
                start = mid+1;
            }
        }
        return answer;

    }
}
