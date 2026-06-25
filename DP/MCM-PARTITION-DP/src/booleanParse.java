//https://www.geeksforgeeks.org/dsa/boolean-parenthesization-problem-dp-37/

public class booleanParse {
    static final int MOD = 1003;
    static int countWays(String s) {
        int n = s.length();
        Long[][][] dp = new Long[n][n][2];
        return (int) solve(s, 0, n-1, 1,dp);
    }
    static long solve(String s, int i, int j, int isTrue, Long[][][] dp){
        if(i>j) return 0;
        // base case 2: single char(either T or F)
        if(i == j){
            if(isTrue == 1){
                return s.charAt(i) == 'T' ? 1: 0;
            } else {
                return s.charAt(i) == 'F' ? 1 : 0;
            }
        }
        // memo
        if(dp[i][j][isTrue] != null){
            return dp[i][j][isTrue];
        }
        long ways = 0;

        // partition at every index
        for(int ind = i+1; ind<j-1; ind+=2){
            long lT = solve(s, i, ind - 1, 1, dp);
            long lF = solve(s, i, ind - 1, 0, dp);
            long rT = solve(s, ind + 1, j, 1, dp);
            long rF = solve(s, ind + 1, j, 0, dp);

            //now work on operators
            char op = s.charAt(ind);
            if (op == '&') {
                if (isTrue == 1) {
                    ways = (ways + (lT * rT) % MOD) % MOD;
                } else {
                    ways = (ways + (lF * rT) % MOD + (lT * rF) % MOD + (lF * rF) % MOD) % MOD;
                }
            }
            else if (op == '|') {
                if (isTrue == 1) {
                    ways = (ways + (lT * rT) % MOD + (lT * rF) % MOD + (lF * rT) % MOD) % MOD;
                } else {
                    ways = (ways + (lF * rF) % MOD) % MOD;
                }
            }
            else if (op == '^') {
                if (isTrue == 1) {
                    ways = (ways + (lT * rF) % MOD + (lF * rT) % MOD) % MOD;
                } else {
                    ways = (ways + (lT * rT) % MOD + (lF * rF) % MOD) % MOD;
                }
            }
        }
        dp[i][j][isTrue] = ways;
        return ways;
    }

}
