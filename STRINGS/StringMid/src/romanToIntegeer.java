//https://leetcode.com/problems/roman-to-integer/description/

public class romanToIntegeer {
    public int romanToInt(String s){
        int ans =0; //sum of all characters to the right
        int num = 0; // value of the current roman char
        for (int i = s.length()-1; i >=0 ; i--) {
            switch (s.charAt(i)){
                case 'I': num = 1; break;
                case 'V': num = 5; break;
                case 'X': num = 10; break;
                case 'L': num = 50; break;
                case 'C': num = 100; break;
                case 'D': num = 500; break;
                case 'M': num = 1000; break;
            }
            if(4*num <ans) ans-= num;
            else ans+=num;
        }
        return ans;
    }

    public static void main(String[] args) {
        String s = "LI";
        romanToIntegeer sol = new romanToIntegeer();
        System.out.println(sol.romanToInt(s));
    }
}
