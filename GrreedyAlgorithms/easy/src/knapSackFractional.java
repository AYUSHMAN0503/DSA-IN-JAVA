//https://www.geeksforgeeks.org/problems/fractional-knapsack-1587115620/1
import java.util.*;
public class knapSackFractional {
    static class item{
        int value, weight;
        public item(int value, int weight){
            this.value = value;
            this.weight = weight;
        }
    }
    double fractionalKnapsack(int[] val, int[] wt, int capacity) {
        int n = val.length;
        item[] items = new item[n];
        for (int i = 0; i < n; i++) {
            items[i] = new item(val[i], wt[i]);
        }
        // Sort by value/weight ratio (descending)
        Arrays.sort(items, (a, b) -> {
            double r1 = (double) a.value / a.weight;
            double r2 = (double) b.value / b.weight;
            return Double.compare(r2, r1);
        });
        double totalVal = 0.0;
        for (item item : items) {
            if (capacity == 0) break;
            if (item.weight <= capacity) {
                totalVal += item.value;
                capacity -= item.weight;
            } else {
                totalVal += item.value * ((double) capacity / item.weight);
                capacity = 0;
            }
        }
        return totalVal;
    }
}
