import java.util.Stack;

//https://www.geeksforgeeks.org/problems/the-celebrity-problem/1
public class celebProblem {
    public int celebrity(int[][] m) {
        // Size of the given matrix
        int n = m.length;
        int candidate = 0;
        for(int i =1; i<n; i++){
            if(m[candidate][i] == 1){
                candidate = i;
            }
        }
        for(int i =0; i<n; i++){
            if(i == candidate) continue;
            if(m[candidate][i] == 1 || m[i][candidate] == 0){
                return -1;
            }
        }
        return candidate;
    }
    public int celebrityStack(int[][] m){
        int n = m.length;
        Stack<Integer> st = new Stack<>();
        for(int i =0; i<n; i++){
            st.push(i);
        }
        while(st.size()>1){
            int a = st.pop();
            int b = st.pop();
            if(m[a][b] == 1){
                st.push(b);
            } else {
                st.push(a);
            }
        }
        int candidate = st.pop();
        //verify the candidate
        for(int i =0; i<n; i++){
            if(i == candidate) continue; // thats himself
            //should know no one
            if(m[candidate][i] == 1){
                return -1;
            }
            //everyone should know him
            if(m[i][candidate] == 0){
                return -1;
            }
        }
        return candidate;
    }
}
