public class queueUsingArrays {

    private int[] arr;
    private int start, end, currSize, maxSize;

    public queueUsingArrays(int maxSize) {
        this.maxSize = maxSize;
        arr = new int[maxSize];
        start = -1;
        end = -1;
        currSize = 0;
    }

    public void push(int newElement) {
        if (currSize == maxSize) {
            System.out.println("Queue is Full");
            return;
        }

        if (currSize == 0) {
            start = 0;
            end = 0;
        } else {
            end = (end + 1) % maxSize;
        }

        arr[end] = newElement;
        currSize++;
    }

    public int pop() {
        if (currSize == 0) {
            System.out.println("Queue is Empty");
            return -1;
        }

        int popped = arr[start];

        if (currSize == 1) {
            start = -1;
            end = -1;
        } else {
            start = (start + 1) % maxSize;
        }

        currSize--;
        return popped;
    }

    public int top() {
        if (currSize == 0) {
            System.out.println("Queue is Empty");
            return -1;
        }
        return arr[start];
    }

    public int size() {
        return currSize;
    }
}
