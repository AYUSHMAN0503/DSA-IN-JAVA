//https://www.geeksforgeeks.org/problems/sort-a-stack/1
//O(n square)

import java.util.Stack;

public class sortAStack {
    public Stack<Integer> sort(Stack<Integer> s){
        if(!s.isEmpty()){
            int top = s.pop();
            sort(s);//recursively sort
            insertSorted(s, top); //// Insert popped element in sorted position
        }
        return s;
    }
    //    // Helper function to insert element in sorted position
    private void insertSorted(Stack<Integer> s, int element){
        if(s.isEmpty() || element>s.peek()){
            s.push(element);
            return;
        }
        int temp = s.pop();
        insertSorted(s, element);
        s.push(temp); //// Backtracking step
    }
}
