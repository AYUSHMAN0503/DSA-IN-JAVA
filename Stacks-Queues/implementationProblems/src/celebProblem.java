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
}
