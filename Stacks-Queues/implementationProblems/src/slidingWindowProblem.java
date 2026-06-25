import java.util.ArrayDeque;
import java.util.Deque;

public class slidingWindowProblem {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        // deque stores indices of elements in decreasing order
        Deque<Integer> window = new ArrayDeque<>();

        int[] result = new int[n - k + 1];

        for (int i = 0; i < n; i++) {
            // remove indices that are outside the current window
            if (!window.isEmpty() && window.peekFirst() <= i - k) {
                window.pollFirst();
            }
            // maintain decreasing order (remove smaller elements)
            while (!window.isEmpty() && nums[window.peekLast()] < nums[i]) {
                window.pollLast();
            }
            // add current index to the deque
            window.offerLast(i);
            // once the first window is formed
            if (i >= k - 1) {
                // front of deque contains index of max element
                result[i - k + 1] = nums[window.peekFirst()];
            }
        }
        return result;
    }
}

/*nums = [1, 3, -1, -3, 5, 3, 6, 7]
k = 3


🔁 What Happens at Each Step:
Index 0, Value = 1
Deque empty → add 0
Window not full yet

Index 1, Value = 3
3 > nums[0] → pop 0
Add 1 → max of current window will be 3

Index 2, Value = -1
-1 < 3 → keep 1
Add 2
Window is now full → output nums[1] = 3

Index 3, Value = -3
-3 < -1 → keep both 1 and 2
Add 3
Output nums[1] = 3

Index 4, Value = 5
5 > -3 → pop 3
5 > -1 → pop 2
5 > 3 → pop 1
Add 4
Output nums[4] = 5

Index 5, Value = 3
3 < 5 → keep 4
Add 5
Output nums[4] = 5

Index 6, Value = 6
6 > 3 → pop 5
6 > 5 → pop 4
Add 6
Output nums[6] = 6

Index 7, Value = 7
7 > 6 → pop 6
Add 7
Output nums[7] = 7

✅ Final Output
java
Copy code
[3, 3, 5, 5, 6, 7]
*/