import java.util.HashMap;
import java.util.Stack;

//✅ Why It Works in O(n):
//Each element is pushed and popped at most once.
//That’s why it’s O(n) — despite looking like nested logic.

//https://leetcode.com/problems/next-greater-element-i/description/
//  monotonic stack decreasing order..
public class nextGreaterElement {
    public int[] nextGreElement(int[] nums1, int[] nums2){
        HashMap<Integer, Integer> nextGreater = new HashMap<>();
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < nums2.length; i++) {
            int current = nums2[i];
            while(!stack.isEmpty() && current>stack.peek()){
                int top = stack.pop();
                nextGreater.put(top,current);
            }
            stack.push(current);
        }

        int[] result = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            int value = nums1[i];
            result[i] = nextGreater.getOrDefault(value, -1);
        }
        return result;
    }
}
