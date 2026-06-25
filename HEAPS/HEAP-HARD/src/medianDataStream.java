//https://leetcode.com/problems/find-median-from-data-stream/
/* Time Complexity:

addNum() → O(log n)

findMedian() → O(1)

Space Complexity: O(n) (to store the stream in two heaps)*/
import java.util.Collections;
import java.util.PriorityQueue;

public class medianDataStream {
    private PriorityQueue<Integer> left;
    private PriorityQueue<Integer> right;

    public void MedianFinder(){
        left = new PriorityQueue<>(Collections.reverseOrder()); //max heap
        right = new PriorityQueue<>(); //min heap
    }

    /*All elements in left ≤ all elements in right
    left.size() is either equal to or 1 more than right.size()*/

    public void addNum(int num){
        left.offer(num);
        //Because the largest element of left is now moved to right.
        //So left now contains strictly smaller elements.
        right.offer(left.poll());
        if(left.size()< right.size()){
            left.offer(right.poll());
        }
    }
    public double findMedian(){
        //Now computing median is easy:
        //If odd → left has one extra → median = left.peek().
        //If even → median = average of left.peek() and right.peek().
        if (left.size() > right.size()) {
            return left.peek(); // odd count
        } else {
            return (left.peek() + right.peek()) / 2.0; // even count
        }
    }
}
