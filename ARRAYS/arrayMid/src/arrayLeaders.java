import java.util.ArrayList;
import java.util.Collections;

public class arrayLeaders {
    static ArrayList<Integer> leaders(int[] arr) {
        ArrayList<Integer> res = new ArrayList<>();
        int n = arr.length;
        int maxRight = arr[n-1];
        res.add(arr[n-1]);
        for(int i = n-2; i>=0; i--){
            if(arr[i]>= maxRight){
                maxRight = arr[i];
                res.add(arr[i]);
            }
        }
        Collections.reverse(res);
        return res;
    }

    public static void main(String[] args) {
        arrayLeaders sol = new arrayLeaders();
        int[] arr = {9,2,6,3,5,1};
        System.out.println(sol.leaders(arr));
    }
}
