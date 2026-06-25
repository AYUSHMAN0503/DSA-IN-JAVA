//https://leetcode.com/problems/largest-odd-number-in-string/description/

public class largestOddNumber {
    public String largestoddNumber(String num) {
        for (int i = num.length()-1; i >= 0 ; i--) {
            if((num.charAt(i) % 2) != 0){
                return num.substring(0, i+1);
            }
        }
        return "";
    }

    public static void main(String[] args) {
        String num = "50212";
        largestOddNumber sol = new largestOddNumber();
        System.out.println(sol.largestoddNumber(num));
    }
}
