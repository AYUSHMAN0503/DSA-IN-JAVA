//https://leetcode.com/problems/min-stack/description/

//o(1) tc
/*✅ Use Two Stacks:
mainStack: stores all the values
minStack: stores the minimum values seen so far

Key Idea:
When you push a value x:
Push it to mainStack
Also push it to minStack if:
minStack is empty, or
x ≤ minStack.peek()

When you pop:
If the popped value is equal to minStack.peek(), pop from minStack too.*/

import java.util.Stack;

public class minimumElementMinStack {
    Stack<Integer> mainStack;
    Stack<Integer> minStack;

    public void MinStack(){
        mainStack = new Stack<>();
        minStack = new Stack<>();
    }
    public void push(int val){
        mainStack.push(val);

        if(minStack.isEmpty() || val<=minStack.peek()){
            minStack.push(val);
        }
    }
    public void pop(){
        int removed = mainStack.pop();
        if(removed == minStack.peek()){
            minStack.pop();
        }
    }

    public int top(){
        return mainStack.peek();
    }
    public int getMin(){
        return minStack.peek();
    }

}
