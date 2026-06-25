//https://leetcode.com/problems/string-to-integer-atoi/description/
// o(n) and O(1)........
public class atoi {
    public int myAtoi(String s){
        int i =0;
        int n = s.length();
        int sign = 1;
        int num = 0;
        //skip leading spaces
        while(i<n && s.charAt(i) == ' '){
            i++;
        }
        //handle sign
        if(i<n && s.charAt(i) == '-'){
            sign = -1;
            i++;
        } else if (i<n && s.charAt(i) == '+'){
            sign = 1;
            i++;
        }
        //convert digits
        while(i<n && Character.isDigit(s.charAt(i))){
            int digit= s.charAt(i) - '0';
            //overflow check before update
            if(num>(Integer.MAX_VALUE-digit)/10){
                if(sign == 1){
                    return Integer.MAX_VALUE;
                } else {
                    return Integer.MIN_VALUE;
                }
            }
            num = num*10+digit;
            i++;
        }
        return num*sign; // apply sign here
    }

    public static void main(String[] args) {
        atoi sol = new atoi();
        String s = "-124azff55";
        System.out.println(sol.myAtoi(s));
    }
}




