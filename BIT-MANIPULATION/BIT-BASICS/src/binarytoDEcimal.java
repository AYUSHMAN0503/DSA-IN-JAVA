public class binarytoDEcimal {
    public static int convertToDecimal(String s){
        if (s.equals("0")) return 0;
        int len = s.length();
        int p2 = 1, num = 0;
        for(int i = len-1; i>=0; i--){
            if(s.charAt(i) == '1'){
                num = num +p2;
            }
            p2 = p2 * 2;
        }
        return num;
    }

    public static void main(String[] args) {
        String s = "1101";
        System.out.println(convertToDecimal(s));
    }
}
