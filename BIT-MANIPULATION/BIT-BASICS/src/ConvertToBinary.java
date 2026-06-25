public class ConvertToBinary {
    public static String convert(int n){
        StringBuilder res = new StringBuilder();
        if(n==0) return "0"; //edge case
        while(n!= 1){
            if(n%2 == 1) res.append(1);
            else res.append(0);
            n/=2;
        }
        res.append(1);
        return res.reverse().toString();
    }

    public static void main(String[] args) {
        int n = 32;
        System.out.println(convert(n));
    }
}
