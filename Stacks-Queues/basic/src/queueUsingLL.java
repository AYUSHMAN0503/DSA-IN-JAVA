public class queueUsingLL {

    public class QueueNode {
        public int data;
        public QueueNode next;

        public QueueNode(int a) {
            this.data = a;     // using this ONLY here
            this.next = null;  // using this ONLY here
        }
    }

    QueueNode front, rear;

    void push(int a) {
        QueueNode newNode = new QueueNode(a);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    int pop() {
        if (front == null) {
            return -1; // queue underflow
        }

        int value = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return value;
    }
}
