//https://leetcode.com/problems/count-primes/description/

public class sieveOfErastothenes {
    public int countPrimes(int n) {
        if(n<=2) return 0;
        int[] prime = new int[n];
        for (int i = 2; i < prime.length; i++) {
            prime[i] = 1;
        }
        prime[0] = 0;
        prime[1] = 0;
        for (int i = 2; i*i <n; i++) {
            if(prime[i] == 1){
                for (int j = i*i; j <n ; j+=i) {
                    /*✅ So j += i = “jump through the array by steps of i, marking off the multiples of i as composite (not prime).”*/
                    prime[j] = 0;
                }
            }
        }
        int count = 0;
        for (int i = 2; i < n; i++) {
            if(prime[i] == 1) count++;
        }
        return count;
    }
    public static void main(String[] args) {
        sieveOfErastothenes obj = new sieveOfErastothenes();
        System.out.println(obj.countPrimes(10)); // Output: 4
    }
}
