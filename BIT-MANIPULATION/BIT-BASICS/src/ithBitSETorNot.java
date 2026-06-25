public class ithBitSETorNot {
    public static boolean checkIthBit(int n, int i){

        return (n&(1<<i)) != 0;
    }

    public static void main(String[] args) {
        int n = 5;
        int i = 2;
        System.out.println(checkIthBit(n,i));
    }
}
