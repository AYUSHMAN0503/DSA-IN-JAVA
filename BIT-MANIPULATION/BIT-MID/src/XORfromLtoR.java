//https://www.geeksforgeeks.org/problems/find-xor-of-numbers-from-l-to-r/1

public class XORfromLtoR {
    public static int findXOR(int l, int r) {
        return (calcXOR(l-1) ^ calcXOR(r));
    }
    static int calcXOR(int n){
        if(n % 4 == 1){
            return 1;
        } else if(n%4 == 2){
            return n+1;
        } else if(n%4==3){
            return 0;
        } else return n;
    }

    public static void main(String[] args) {
        XORfromLtoR sol = new XORfromLtoR();
        int l = 4;
        int r = 8;
        System.out.println(sol.findXOR(l,r));
    }
    //naive
    public int findXOR1(int l, int r) {
        int xor = 0;
        for (int i = l; i < r; i++) {
            xor = xor ^i;
        }
        return xor;
    }
}
