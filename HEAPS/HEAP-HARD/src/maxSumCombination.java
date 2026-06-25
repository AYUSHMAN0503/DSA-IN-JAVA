import java.util.*;

public class maxSumCombination {
    static class Pair{
        int sum;
        int i;
        int j;
        Pair(int sum, int i, int j){
            this.sum = sum;
            this.i = i;
            this.j = j;
        }
    }
    public ArrayList<Integer> topKSumPairs(int[] a, int[] b, int k) {
        int n = a.length;
        // Step 1: Sort both arrays in descending order
        Arrays.sort(a);
        Arrays.sort(b);
        //max heap - largest sum first
        PriorityQueue<Pair> maxHeap = new PriorityQueue<>((x,y) -> y.sum - x.sum);
        // to avoid duplicate (i,j) pairs
        HashSet<String> vis = new HashSet<>();
        //step 2: insert the largest possible sum
        int i = n-1;
        int j = n-1;

        maxHeap.offer(new Pair(a[i] + b[j], i, j));
        vis.add(i+","+j);

        ArrayList<Integer> result = new ArrayList<>();
        //extract top k sums
        while(k-- >0 && !maxHeap.isEmpty()){
            Pair current = maxHeap.poll();
            result.add(current.sum);

            int x = current.i, y = current.j;
            //now check the next  two candidates i-1,j(move left in array a) and i,j-1(move left in array b)

            if(x-1>= 0){
                String key1 = (x-1)+","+y;
                if(!vis.contains(key1)){
                    maxHeap.offer(new Pair(a[x-1]+b[y], x-1,y));
                    vis.add(key1);
                }
            }
            if (y-1>=0){
                String key2 = x + "," + (y-1);
                if(!vis.contains(key2)){
                    maxHeap.offer(new Pair(a[x]+b[y-1],x,y-1));
                    vis.add(key2);
                }
            }

        }
        return result;
    }

    public static void main(String[] args) {
        int[] a = {1,4,2,3};
        int[] b = {2,5,1,6};
        int k = 3;
        maxSumCombination sol = new maxSumCombination();
        System.out.println(sol.topKSumPairs(a, b, k));
    }
}
