//https://leetcode.com/problems/sum-of-beauty-of-all-substrings/description/
// explaination:
/*
s = "aabcb"
[0, 0, 1, 1, 1]  (from index 0)
[0, 0, 0, 1]     (from index 1)
[0, 0, 1]        (from index 2)
[0, 0]           (from index 3)
[0]              (from index 4)
total sum =5
*/

// O(n sqaure * 26): tc
// sc: O(26) = O(1)

public class  sumOfBeauty {
    public int beautySum(String s) {
        int totalBeauty = 0;
        int n = s.length();
        for (int i = 0; i < n; i++) {
            int[] freq = new int[26];
            for (int j = i; j < n; j++) {
                char ch = s.charAt(j);
                freq[ch - 'a']++;

                int max = 0; // store krega higest freq ko
                int min = Integer.MAX_VALUE; // ye lowest ko

                // ye subarray mai min aur max dhundega..
                for (int k = 0; k < 26; k++) {
                    if(freq[k] > 0){
                        max = Math.max(max,freq[k]);
                        min = Math.min(min, freq[k]);
                    }
                }
                totalBeauty += (max-min);
            }
        }
        return totalBeauty;
    }

    public static void main(String[] args) {
        sumOfBeauty sol = new sumOfBeauty();
        String s = "aabcb";
        System.out.println(sol.beautySum(s));
    }
}
