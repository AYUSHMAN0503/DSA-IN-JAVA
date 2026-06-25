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
        // code here
        List<Integer> res = new ArrayList<>();
        while (N != 1) {
            res.add(spf[N]);
            N = N / spf[N];
        }
        return res;
    }
}
class Practice{
    static int max = 100100;
    static int[] sie = new int[max];

    static void sieve(){
        sie[1] = 1;
        for(int i =2; i<max; i++){
            sie[i] = i;
        }
        for(int i =4; i<max; i+=2){
            sie[i] = 2;
        }
        for(int i =3; i*i<max; i++){
            if(sie[i] == i){
                for(int j = i*i; j<max; j+=i){
                    if(sie[j] == j){
                        sie[j] = i;
                    }
                }
            }
        }
    }
    static List<Integer> findPrime(int n){
        List<Integer> res = new ArrayList<>();
        while(n!=1){
            res.add(sie[n]);
            n= n/sie[n];
        }
        return res;
    }
}

class primeFactorisationUsingSievee {
    static int MAX = 200000;
    static int[] spf = new int[MAX+1]; //sieve array
    static void sieve() {
        for(int i = 0; i<MAX; i++){
            spf[i] = i;
        }
        for (int i = 2; i*i <= MAX ; i++) {
            if (spf[i] == i) { // i is prime
                for (int j = i * i; j <= MAX; j += i) {
                    if (spf[j] == j) { // if only it hasn't been marked
                        spf[j] = i; //then mark it with smallest
                    }
                }
            }
        }
    }

    static List<Integer> findPrimeFactors(int N) {
        List<Integer> result = new ArrayList<>();

        while(N>1){
            int factor = spf[N];
            result.add(factor);
            while(N%factor == 0){
                N/= factor;
            }
        }
        return result;

    }
}
