//https://www.geeksforgeeks.org/problems/implement-stack-using-array/1
import java.util.*;
public class stackUsingArr {
    int size = 10000;
    int arr[] = new int[size];
    int top = -1;
    void push(int x){
        top++;
        arr[top] =x;
    }
    int pop(){
        if(top == -1) return -1;
        int x = arr[top];
        top --;
        return x;
    }
    int top(){
        return arr[top];
    }
    int size(){
        return top+1;
    }

    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(5);
        s.push(6);
        s.push(7);

        System.out.println(s);
        System.out.println(s.pop());

    }
}
