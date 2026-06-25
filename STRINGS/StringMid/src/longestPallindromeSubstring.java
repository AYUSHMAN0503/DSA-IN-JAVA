//https://leetcode.com/problems/longest-palindromic-substring/
//0(n sqaure)
public class longestPallindromeSubstring {
    public String longestPalindrome(String s) {
        if (s == null || s.length() < 1) return "";
        int start = 0, end = 0;
        for (int i = 0; i < s.length(); i++) {
            // Odd length palindrome (center at i)
            int len1 = expandFromCenter(s, i, i);
            // Even length palindrome (center between i and i+1)
            int len2 = expandFromCenter(s, i, i + 1);
            int len = Math.max(len1, len2);

            // Update the longest range if a longer palindrome is found
            if (len > end - start) {
                start = i - (len - 1) / 2;
                end = i + len / 2;
            }
        }
        return s.substring(start, end + 1);
    }
    // Helper function to expand around center
    private int expandFromCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        // Length of palindrome = right - left - 1 (because both crossed valid bounds)
        return right - left - 1;
    }

    public static void main(String[] args) {
        longestPallindromeSubstring sol = new longestPallindromeSubstring();
        String input = "babad";
        System.out.println(sol.longestPalindrome(input));  // Output: "bab" or "aba"
    }
}
