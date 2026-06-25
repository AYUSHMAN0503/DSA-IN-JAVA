import java.util.Arrays;

class MinHeap {
    private int[] heap;
    private int size;
    private int capacity;

    public MinHeap(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.heap = new int[capacity];
    }

    private int parent(int i) { return (i - 1) / 2; }
    private int left(int i) { return (2 * i + 1); }
    private int right(int i) { return (2 * i + 2); }

    private void ensureCapacity() {
        if (size == capacity) {
            heap = Arrays.copyOf(heap, capacity * 2);
            capacity *= 2;
        }
    }

    public void insert(int value) {
        ensureCapacity();
        heap[size] = value;
        size++;
        upHeap(size - 1);
    }

    private void upHeap(int i) {
        while (i > 0 && heap[i] < heap[parent(i)]) {
            swap(i, parent(i));
            i = parent(i);
        }
    }

    public int extractMin() {
        if (size == 0) throw new IllegalStateException("Heap is empty");
        int min = heap[0];
        heap[0] = heap[size - 1];
        size--;
        downHeap(0);
        return min;
    }

    private void downHeap(int i) {
        int smallest = i;
        int left = left(i);
        int right = right(i);

        if (left < size && heap[left] < heap[smallest]) smallest = left;
        if (right < size && heap[right] < heap[smallest]) smallest = right;

        if (smallest != i) {
            swap(i, smallest);
            downHeap(smallest);
        }
    }

    public int peekMin() {
        if (size == 0) throw new IllegalStateException("Heap is empty");
        return heap[0];
    }

    private void swap(int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }
}

// ---------------- MAX HEAP ----------------
class MaxHeap {
    private int[] heap;
    private int size;
    private int capacity;

    public MaxHeap(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.heap = new int[capacity];
    }

    private int parent(int i) { return (i - 1) / 2; }
    private int left(int i) { return (2 * i + 1); }
    private int right(int i) { return (2 * i + 2); }

    private void ensureCapacity() {
        if (size == capacity) {
            heap = Arrays.copyOf(heap, capacity * 2);
            capacity *= 2;
        }
    }

    public void insert(int value) {
        ensureCapacity();
        heap[size] = value;
        size++;
        upHeap(size - 1);
    }

    private void upHeap(int i) {
        while (i > 0 && heap[i] > heap[parent(i)]) {
            swap(i, parent(i));
            i = parent(i);
        }
    }

    public int extractMax() {
        if (size == 0) throw new IllegalStateException("Heap is empty");
        int max = heap[0];
        heap[0] = heap[size - 1];
        size--;
        downHeap(0);
        return max;
    }

    private void downHeap(int i) {
        int largest = i;
        int left = left(i);
        int right = right(i);

        if (left < size && heap[left] > heap[largest]) largest = left;
        if (right < size && heap[right] > heap[largest]) largest = right;

        if (largest != i) {
            swap(i, largest);
            downHeap(largest);
        }
    }

    public int peekMax() {
        if (size == 0) throw new IllegalStateException("Heap is empty");
        return heap[0];
    }

    private void swap(int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }
}

// ---------------- DRIVER ----------------
 class HeapDemo {
    public static void main(String[] args) {
        // MIN HEAP DEMO
        MinHeap minHeap = new MinHeap(5);
        minHeap.insert(10);
        minHeap.insert(20);
        minHeap.insert(5);
        minHeap.insert(30);
        System.out.println("MinHeap Peek: " + minHeap.peekMin()); // 5
        System.out.println("Extract Min: " + minHeap.extractMin()); // 5
        System.out.println("MinHeap Peek after extract: " + minHeap.peekMin()); // 10

        // MAX HEAP DEMO
        MaxHeap maxHeap = new MaxHeap(5);
        maxHeap.insert(10);
        maxHeap.insert(20);
        maxHeap.insert(5);
        maxHeap.insert(30);
        System.out.println("MaxHeap Peek: " + maxHeap.peekMax()); // 30
        System.out.println("Extract Max: " + maxHeap.extractMax()); // 30
        System.out.println("MaxHeap Peek after extract: " + maxHeap.peekMax()); // 20
    }
}


