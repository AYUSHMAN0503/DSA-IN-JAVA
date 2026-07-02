import org.w3c.dom.ls.LSOutput;

public class setUnsetRightmost {
    static int unset(int n){
        return n &(n-1);
    }
    static int set(int n){
        return n | (n+1);
    }

    public static void main(String[] args) {
        int n = 7;
        System.out.println(unset(n));
        System.out.println(set(n));
    }
}
