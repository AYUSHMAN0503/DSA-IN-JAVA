public class countSubStringABC {
    public int countSubString(String s){
        int n = s.length();
        int[] freq = new int[3];
        int left = 0;
        int count = 0;
        for(int right = 0; right<n; right++){

            freq[s.charAt(right) - 'a']++;
            while(freq[0] >0 && freq[1] >0 && freq[2]>0){
                count+=(n-right);
                freq[s.charAt(left) - 'a']--;
                left++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        countSubStringABC sol = new countSubStringABC();
        String s= "abcabc";
        System.out.println(sol.countSubString(s));
    }
}
