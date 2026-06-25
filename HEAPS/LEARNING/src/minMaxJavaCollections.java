import java.util.*;

public class minMaxJavaCollections {
    public static void main(String[] args) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.add(10);
        minHeap.add(5);
        minHeap.add(5);
        minHeap.add(30);
        minHeap.add(20);

        System.out.println("Min Heap Peek: " + minHeap.peek()); // 5
        System.out.println("Extract Min: " + minHeap.poll());  // 5
        System.out.println("New Min Peek: " + minHeap.peek()); // 10

        //MAX - HEAP
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        maxHeap.add(10);
        maxHeap.add(5);
        maxHeap.add(30);
        maxHeap.add(20);

        System.out.println("Max Heap Peek: " + maxHeap.peek()); // 30
        System.out.println("Extract Max: " + maxHeap.poll());  // 30
        System.out.println("New Max Peek: " + maxHeap.peek()); // 20
    }
}
