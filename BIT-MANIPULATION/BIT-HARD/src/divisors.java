//https://www.geeksforgeeks.org/problems/all-divisors-of-a-number/1

import java.util.*;

public class divisors {
    public List<Integer> print_divisors(int n) {

        // List to store all divisors of n
        List<Integer> result = new ArrayList<>();

        // Iterate only till i * i <= n (i.e., up to sqrt(n))
        // Divisors always come in pairs: (i, n/i)
        for (int i = 1; i * i <= n; i++) {

            // If i divides n, then i is a divisor
            if (n % i == 0) {

                // Add the smaller divisor
                result.add(i);

                // Add the paired divisor (n / i)
                // Check avoids adding same number twice when n is a perfect square
                if (n / i != i) {
                    result.add(n / i);
                }
            }
        }

        // Return the list of divisors (not sorted)
        return result;
    }
}
