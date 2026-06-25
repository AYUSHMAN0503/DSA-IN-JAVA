import java.util.Stack;

//https://leetcode.com/problems/online-stock-span/description/
// O(1) amortized time per query...
//O(n) space for n days' worth of data
public class StockSpanOnline {
    private Stack<int[]> stack; // each element is [price, span]
    public void StockSpanner(){
        stack = new Stack<>();
    }
    public int next(int price){
        int span = 1;
        //pop all elements with price <= current price..
        while(!stack.isEmpty() && stack.peek()[0]<=price){
            span += stack.pop()[1]; // accumulate spans
        }
        stack.push(new int[]{price, span});
        return span;
    }
}
