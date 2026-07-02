public class checkNumberIsOddOrNot {
    static int check(int n){
        if((n&1) !=0){
            return 1;
        } else return 0;
    }

    public static void main(String[] args) {
        checkNumberIsOddOrNot sol = new checkNumberIsOddOrNot();
        int num = 111;
        int ans = sol.check(num);
        System.out.println(ans);
    }

}
