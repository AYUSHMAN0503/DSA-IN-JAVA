//https://leetcode.com/problems/implement-stack-using-queues/description/
// poll method queue ke head ko nikalta hai..
// push will take O(n) others will take O(1)...
import java.util.LinkedList;
import java.util.*;

public class stackUsingqueue {
    Queue<Integer> q1;
    Queue<Integer> q2;
    public void myStack(){
        q1 = new LinkedList<>(); //actual
        q2 = new LinkedList<>(); //helper queue
    }
    //push element x into stack
    public void push(int x){
        q2.add(x);
        // q1 to q2
        while(!q1.isEmpty()){
            q2.add(q1.poll()); // poll means pehla element first
        }
        // swap q1 and q2
        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;
    }
    private int pop(){
        return q1.poll();
    }
    private int top(){
        return q1.peek();
    }
    private boolean empty(){
        return q1.isEmpty();
    }


}
