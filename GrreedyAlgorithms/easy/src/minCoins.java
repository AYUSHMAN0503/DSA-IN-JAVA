//https://www.geeksforgeeks.org/problems/-minimum-number-of-coins4426/1
import java.util.*;
public class minCoins {
    static List<Integer> minPartition(int N) {
        int[] denomination = {1,2,5,10,20,50,100,200,500,2000};
        List<Integer> count = new ArrayList<>();
        for (int i = denomination.length-1; i>=0; i--) {
            while(N>=denomination[i]){
                N-=denomination[i];
                count.add(denomination[i]);
            }
        }
        return count;
    }

    public static void main(String[] args) {
        minCoins sol = new minCoins();
        int N = 5000;
        System.out.println(sol.minPartition(N));
    }
}
