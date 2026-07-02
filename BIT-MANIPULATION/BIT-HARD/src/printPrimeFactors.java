import java.util.ArrayList;
import java.util.List;

public class printPrimeFactors {
    public static ArrayList<Integer> primeFac(int n){
        ArrayList<Integer> result = new ArrayList<>();
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if(n% i == 0){
                result.add(i);
                while(n%i == 0){
                    n = n/i; // remove all the those divisible
                }
            }
        }
        if(n!=1) result.add(n);
        return result;
    }
    public static void main(String[] args) {
//        printPrimeFactors sol = new printPrimeFactors();
        int n = 780;
        System.out.println(primeFac(n));
    }
    public static ArrayList<Integer> prac(int n ){
        ArrayList<Integer> res = new ArrayList<>();
        for(int i = 2; i<= Math.sqrt(n); i++){
            if(n%i == 0){
                res.add(i);
                while(n%i == 0){
                    n/=i;
                }
            }
        }
        if(n!=1) res.add(n);
        return res;
    }

}
