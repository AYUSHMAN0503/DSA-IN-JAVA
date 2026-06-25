//https://leetcode.com/problems/longest-repeating-character-replacement/description/

public class charReplacement {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int left = 0, maxFreq = 0, result = 0;
        int[] count = new int[26];

        for (int right = 0; right < n; right++) {
            count[s.charAt(right) - 'A']++;
            /*'A' - 'A' = 65 - 65 = 0
             → goes into count[0]
            'B' - 'A' = 66 - 65 = 1
            → goes into count[1]
            */
            maxFreq = Math.max(maxFreq, count[s.charAt(right)-'A']);

            int windowLength = right-left+1;
            if(windowLength- maxFreq>k){
                count[s.charAt(left) - 'A']--;
                left++;
            }
            result = Math.max(result, right-left+1);
        }
        return result;
    }
}
