public class countNoOfSETbits {
    static int count(int n){
        int count = 0;
        while(n>0){
            count += (n & 1);
            n=n>>1;
        }
        return count;
    }

    public static void main(String[] args) {
        int n = 13;
        System.out.println(count(n));
    }
}
