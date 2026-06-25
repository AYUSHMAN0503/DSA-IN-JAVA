public class frogJumpK {
    public int unvisitedLeaves(int N, int leaves, int frogs[]) {


    }
}
/*import java.util.*;

public class FrogJumpMemoK {
    public static int frogJump(int i, int[] height, int k, int[] dp) {
        if (i == 0) return 0;
        if (dp[i] != -1) return dp[i];

        int minCost = Integer.MAX_VALUE;

        for (int j = 1; j <= k; j++) {
            if (i - j >= 0) {
                int jumpCost = frogJump(i - j, height, k, dp) +
                               Math.abs(height[i] - height[i - j]);
                minCost = Math.min(minCost, jumpCost);
            }
        }

        dp[i] = minCost;
        return dp[i];
    }

    public static void main(String[] args) {
        int[] height = {10, 20, 30, 10}; // example
        int k = 3;
        int n = height.length;
        int[] dp = new int[n];
        Arrays.fill(dp, -1);

        System.out.println("Minimum cost: " + frogJump(n - 1, height, k, dp));
    }
}
*/
