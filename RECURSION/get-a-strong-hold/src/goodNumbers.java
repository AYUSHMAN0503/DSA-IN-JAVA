//https://leetcode.com/problems/count-good-numbers/description/
//A digit string is good if the digits (0-indexed) at even indices are even and the digits at odd indices are prime (2, 3, 5, or 7).

public class goodNumbers {
    static final int MOD =  1_000_000_007;
    public int countGoodNumbers(long n){
        long even = (n+1)/2;
        long odd = n/2;

        long first = modPow(5, even)%MOD;
        long second = modPow(4, odd)%MOD;
        return (int)((first*second)%MOD);
    }
    private long modPow(long x, long n){
        if(n == 0) return 1;
        long temp = modPow(x, n/2); //x is base, n is power.

        if(n%2 == 0){
            return (temp*temp)%MOD;
        } else {
            return (x* temp *temp)%MOD; // yahase jo return hoga vo temp m jaega, again!!
        }
    }
}
