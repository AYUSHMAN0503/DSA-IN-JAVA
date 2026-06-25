//https://www.geeksforgeeks.org/problems/implement-stack-using-linked-list/1
import java.util.*;

public class stackUsingLL {

    public class StackNode {
        int data;
        StackNode next;

        public StackNode(int data) {
            this.data = data;   // using this ONLY here
            this.next = null;
        }
    }

    StackNode top = null;

    void push(int a) {
        StackNode newNode = new StackNode(a);
        newNode.next = top;
        top = newNode;
    }

    int pop() {
        if (top == null) {
            return -1;
        }
        int value = top.data;
        top = top.next;
        return value;
    }

    int peek() {
        if (top == null) {
            return -1;
        }
        return top.data;
    }

    public static void main(String[] args) {
        stackUsingLL s = new stackUsingLL();
        s.push(10);
        s.push(20);

        System.out.println(s.pop());  // 20
        System.out.println(s.peek()); // 10
    }
}
