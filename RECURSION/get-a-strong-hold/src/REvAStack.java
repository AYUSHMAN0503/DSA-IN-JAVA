//https://www.geeksforgeeks.org/problems/reverse-a-stack/1
import java.util.*;
public class REvAStack {
    static void reverse(Stack<Integer> s) {
        if(!s.isEmpty()){
            int top = s.pop();
            reverse(s);
            insertAtBottom(s, top);
        }
    }
    private static void insertAtBottom(Stack<Integer> s, int value){
        if(s.isEmpty()){
            s.push(value);
            return;
        }
        int temp = s.pop();
        insertAtBottom(s, value);
        s.push(temp);
    }

    public static void main(String[] args) {
//        REvAStack sol = new REvAStack();
        Stack<Integer> s = new Stack<>();
        s.push(1); s.push(2);s.push(3);s.push(4);
        reverse(s);
//        System.out.println("reversed stack: ");
        while(!s.isEmpty()){
            System.out.print(s);
        }
    }
}
