//https://www.naukri.com/code360/problems/ninja-s-training_3621003?source=youtube&campaign=striver_dp_videos&utm_source=youtube&utm_medium=affiliate&utm_campaign=striver_dp_videos

import java.util.Arrays;

public class ninjaTraining {
        // Function to find the maximum points for ninja training
        static int ninjasTraining(int n, int[][] points) {
            // Initialize an array 'prev' to store the maximum points for the previous day
            int[] prev = new int[4];

            // Initialize the first day's maximum points based on the available choices
            prev[0] = Math.max(points[0][1], points[0][2]);
            prev[1] = Math.max(points[0][0], points[0][2]);
            prev[2] = Math.max(points[0][0], points[0][1]);
            prev[3] = Math.max(points[0][0], Math.max(points[0][1], points[0][2]));

            // Iterate through each day starting from the second day
            for (int day = 1; day < n; day++) {
                // Initialize an array 'temp' to store the maximum points for the current day
                int[] temp = new int[4];
                for (int last = 0; last < 4; last++) {
                    temp[last] = 0; // Initialize the maximum points for the current day and last activity
                    // Consider each possible task for the current day
                    for (int task = 0; task <= 2; task++) {
                        if (task != last) { // Ensure that the current task is different from the last
                            // Calculate the points for the current activity and add it to the maximum points from the previous day
                            temp[last] = Math.max(temp[last], points[day][task] + prev[task]);
                        }
                    }
                }
                // Update 'prev' to store the maximum points for the current day
                prev = temp;
            }

            // Return the maximum points achievable after all days (last activity is 3)
            return prev[3];
        }

//    public static int ninjasTraining(int n, int[][] points){
//        int [][] dp = new int[n][4];
//
//        dp[0][0] = Math.max(points[0][1], points[0][2]);
//        dp[0][1] = Math.max(points[0][0], points[0][2]);
//        dp[0][2] = Math.max(points[0][1], points[0][0]);
//        dp[0][3] = Math.max(points[0][1], Math.max(points[0][2], points[0][0]));
//
//        // Iterate through each day and each activity
//        for (int day = 1; day < n; day++) {
//            for (int last = 0; last < 4; last++) {
//                dp[day][last] = 0; // Initialize the maximum points for the current day and last activity
//                // Consider each possible task for the current day
//                for (int task = 0; task <= 2; task++) {
//                    if (task != last) { // Ensure that the current task is different from the last
//                        // Calculate the points for the current activity and add it to the maximum points from the previous day
//                        int activity = points[day][task] + dp[day - 1][task];
//                        // Update the maximum points for the current day and last activity
//                        dp[day][last] = Math.max(dp[day][last], activity);
//                    }
//                }
//            }
//        }
//        return dp[n-1][3];
//    }

    /* memoization*/
//    public static int ninjasTraining(int n, int[][] points) {
//        int[][] dp= new int[n][4];
//        for (int[] row:dp){
//            Arrays.fill(row,-1);
//        }
//        return f(n-1,3, points,dp);
//    }
//    static int f(int day, int last, int[][] points, int [][] dp){
//        if(dp[day][last] != -1) return dp[day][last]; // overlapping subproblems
//        if(day == 0){// base case
//             int maxi = 0;
//            for (int i = 0; i <=2 ; i++) {
//                if(i!= last){
//                    maxi = Math.max(maxi, points[0][i]);
//                }
//            }
//            return dp[day][last]= maxi;
//        }
//        int maxi = 0;
//        for (int i = 0; i <= 2; i++) {
//            if(i!= last){
//                int activity = points[day][i] + f(day-1,i,points, dp);
//                maxi = Math.max(maxi,activity);
//            }
//        }
//        return dp[day][last] = maxi;
//
//    }
}
