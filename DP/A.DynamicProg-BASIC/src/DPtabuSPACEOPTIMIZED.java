//O(n) time and O(1) space

public class DPtabuSPACEOPTIMIZED {
    public static int fib(int n) {
        if(n<=1) return n;
        int prev2 = 0, prev = 1;
        int curr = 0;

        for (int i = 2; i <=n ; i++) {
            curr = prev+ prev2;
            prev2 = prev;
            prev =curr;
        }
        return curr;
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println(fib(n));
    }

    public static int space(int n){
        if(n<=1) return n;
        int prev2 = 0;
        int prev = 1;
        int curr = 0;

        for(int i = 2; i<=n; i++){
            curr = prev+prev2;
            prev2 = prev;
            prev = curr;
        }
        return curr;
    }
}