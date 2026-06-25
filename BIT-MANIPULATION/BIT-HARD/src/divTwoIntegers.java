//https://leetcode.com/problems/divide-two-integers/description/

public class divTwoIntegers {
    public int divide(int dividend, int divisor){
        if(dividend == divisor) return 1;
        // handle overflow case
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }
        //sign cases
//        int sign = 0;
//        if(dividend>=0 && divisor<0) return sign = 1;
//        if(dividend<0 && dividend>0) return sign = 1;
        boolean sign = (dividend>=0) == (divisor>=0); // true if same sign

        // positive long
        long n = Math.abs((long) dividend);
        long d = Math.abs((long) divisor);

        int ans = 0;
        while(n>=d){
            int count = 0;
            while(n>=(d<<(count+1))){
                count++;
            }
            ans += (1<<count);
            n = n- (d<<count);
        }
        return sign?ans:(-1*ans);

    }
}
