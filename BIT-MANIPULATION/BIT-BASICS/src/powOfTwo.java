public class powOfTwo {
    static boolean check(int n){
        return n>0 && (n & (n-1)) ==0;
    }

    public static void main(String[] args) {
        powOfTwo sol = new powOfTwo();
        int n = 8;
        System.out.println(sol.check(n));
    }
}

