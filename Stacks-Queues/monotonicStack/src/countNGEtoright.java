//https://www.geeksforgeeks.org/problems/number-of-nges-to-the-right/1
import java.util.*;
/*| Metric    | Complexity   | Reason
| Time      | O(N + Q) | O(N) to preprocess with stack, O(Q) to answer queries |
| Space     | **O(N)   | For stack and `ngeCount[]`
*/
public class countNGEtoright {
    public static int[] count_NGE(int arr[], int indices[]) {
        int n = arr.length;
        int queries= indices.length;
        int[] ngeArray = new int[n];
        Stack<Integer> seen = new Stack<>();
        for(int i = n-1; i>=0; i--){
            int count = 0;
            // Count how many in stack are > arr[i] using normal loop
            for(int j = 0; j< seen.size(); j++){
                if(seen.get(j) > arr[i]){
                    count++;
                }
            }
            ngeArray[i] = count;
            // Push current element into the stack
            seen.push(arr[i]);
        }
        //prepare result based on indices array;
        int[] res = new int[queries];
        for(int i =0; i< queries; i++){
            res[i] = ngeArray[indices[i]];
        }
        return res;
    }
}
