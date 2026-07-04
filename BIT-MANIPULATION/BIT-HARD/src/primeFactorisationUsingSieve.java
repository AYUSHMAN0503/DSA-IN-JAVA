//https://www.geeksforgeeks.org/problems/prime-factorization-using-sieve/1

import java.util.*;

 //GFG ANSWER
// Back-end complete function Template for Java

class Solution {
    static int MAXN = 100100;
    static int[] spf = new int[MAXN];
    // You must implement this function
    static void sieve() {
        spf[1] = 1;
        for (int i = 2; i < MAXN; i++) spf[i] = i;
        for (int i = 4; i < MAXN; i += 2) spf[i] = 2;

        for (int i = 3; i * i < MAXN; i++) {
            if (spf[i] == i) {
                for (int j = i * i; j < MAXN; j += i) {
                    if (spf[j] == j) {
                        spf[j] = i;
                    }
                }
            }
        }
    }
    static List<Integer> findPrimeFactors(int N) {
        // Look up the smallest prime factor of N using spf[N].
        //Add it to the answer.
        //Divide N by its smallest prime factor.
        //Repeat until N becomes 1.
        List<Integer> res = new ArrayList<>();
        while (N != 1) {
            res.add(spf[N]);
            N = N / spf[N];
        }
        return res;
    }
}
