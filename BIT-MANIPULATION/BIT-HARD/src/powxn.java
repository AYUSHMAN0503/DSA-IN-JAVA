//https://leetcode.com/problems/powx-n/
//binary exponention
public class powxn {
    public double myPow(double x, int n){
        double ans = 1.0;
        long number = n;
        //changing neg to pos
        if(number<0){
            number = -1 * number;
        }
        while(number>0){
            if(number%2 == 1){
                ans = ans*x;
                number = number -1;
            } else{
                x = x*x;
                number = number/2;
            }
        }
        //rechanging the pos to neg, which was done earlier
        if(n<0) ans = (double)(1.0)/(double)(ans);
        return ans;
    }

    public static void main(String[] args) {
        powxn sol = new powxn();
        double x = 2;
        int n = 3;
        System.out.println(sol.myPow(x,n));
    }
}
