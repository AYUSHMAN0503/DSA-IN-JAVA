public class rabinKarp {
    public int repeatedStringMatch(String a, String b) {
        String ans = "";
        int cnt = 0;
        // Keep appending until ans length >= b length
        while(ans.length()<b.length()){
            ans = ans +a;
            cnt++;
        }
        if(a.contains(b)){
            return cnt;
        }
        ans = ans +a;
        cnt++;
        if(a.contains(b)){
            return cnt;
        }
        return -1;
    }
    public int repeatedStringMatchUsingStringBuilder(String a, String b) {

        StringBuilder sb = new StringBuilder();
        int count = 0;

        // Append until length >= b
        while (sb.length() < b.length()) {
            sb.append(a);
            count++;
        }

        // Check if b is substring
        if (sb.indexOf(b) != -1) { //indexOf checks whether a string exists as a contiguous substring and returns its starting position.
            return count;
        }

        // Append one more time to cover overlap cases
        sb.append(a);
        count++;

        if (sb.indexOf(b) != -1) {
            return count;
        }

        return -1;
    }
}

class RabinKarpSolution {

    // Rabin–Karp substring search
    private boolean rabinKarp(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();

        if (m > n) return false;

        int d = 256;              // base (ASCII)
        int mod = 1_000_000_007;  // large prime

        long pHash = 0;  // hash of pattern
        long tHash = 0;  // hash of current window
        long power = 1;  // d^(m-1)

        // Precompute power = d^(m-1)
        for (int i = 0; i < m - 1; i++) {
            power = (power * d) % mod;
        }

        // Initial hash calculation
        for (int i = 0; i < m; i++) {
            pHash = (pHash * d + pattern.charAt(i)) % mod;
            tHash = (tHash * d + text.charAt(i)) % mod;
        }

        // Slide the window
        for (int i = 0; i <= n - m; i++) {

            // If hashes match, verify characters
            if (pHash == tHash) {
                if (text.substring(i, i + m).equals(pattern)) {
                    return true;
                }
            }

            // Compute next window hash
            if (i < n - m) {
                tHash = (tHash - text.charAt(i) * power) % mod;
                if (tHash < 0) tHash += mod;

                tHash = (tHash * d + text.charAt(i + m)) % mod;
            }
        }

        return false;
    }
    public int repeatedStringMatch(String a, String b) {

        StringBuilder sb = new StringBuilder();
        int count = 0;

        // Build string until length >= b
        while (sb.length() < b.length()) {
            sb.append(a);
            count++;
        }

        // First check
        if (rabinKarp(sb.toString(), b)) {
            return count;
        }

        // One extra append for overlap
        sb.append(a);
        count++;

        if (rabinKarp(sb.toString(), b)) {
            return count;
        }

        return -1;
    }
}
