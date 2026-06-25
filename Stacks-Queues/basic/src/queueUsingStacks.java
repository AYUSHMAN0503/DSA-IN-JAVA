//https://leetcode.com/problems/implement-queue-using-stacks/submissions/1682419553/
// O(1)..
//space complexity O(N) where n is the no of elements in the queue...

import java.util.Stack;

class queueUsingStacks {
    Stack<Integer> s1;
    Stack<Integer> s2;

    public void MyQueue() {
        s1 = new Stack<>();
        s2 = new Stack<>();
    }

    // Push always goes to s1
    public void push(int x) {
        s1.push(x);
    }

    // Pop from s2 if not empty; else transfer from s1
    public int pop() {
        shiftStacks();
        return s2.pop();
    }

    // Peek the front (top of s2)
    public int peek() {
        shiftStacks();
        return s2.peek();
    }

    // Empty if both stacks are empty
    public boolean empty() {
        return s1.isEmpty() && s2.isEmpty();
    }

    // Transfer elements from s1 to s2 if s2 is empty
    private void shiftStacks() {
        if (s2.isEmpty()) {
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
        }
    }
}

/*Here’s what happens:
push(1):

s1 = [1], s2 = []

Transfer → s2 = [1], s1 = []

push(2):

s1 = [2], s2 = [1]

s2.isEmpty() == false, so skip transfer

Now:

peek() looks at s2.peek() → returns 1 ✅

So far so good.

But now let's do:

pop(); // removes 1
peek(); // should return 2
pop() removes 1 from s2

Now s2 = [], s1 = [2]

peek() calls s2.peek() → ❌ throws exception!

Because s2 is empty and you didn’t transfer from s1 → s2 — you never called shiftStacks() again.

*/

