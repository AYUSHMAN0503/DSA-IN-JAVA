//https://leetcode.com/problems/hand-of-straights/description/

import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.TreeMap;

public class  handOfStraights {
    /*  Count frequency of every card.
        Put all unique cards into a Min Heap.
        Always start from the smallest available card.
        Try to build a consecutive group of size groupSize.
        Decrease frequencies.
        Remove cards from heap when their frequency becomes 0.*/
    public boolean isNStraightHand(int[] hand, int groupSize){
        int n = hand.length;
        if(n%groupSize !=0){
            return false;
        }
        HashMap<Integer, Integer> freq = new HashMap<>();
        for(int card: hand){
            freq.put(card, freq.getOrDefault(card,0)+1);
        }
        PriorityQueue<Integer> minHeap= new PriorityQueue<>();
        for(int card: freq.keySet()){
            minHeap.offer(card);
        }
        while(!minHeap.isEmpty()){
            int start = minHeap.peek();
            for(int card =start; card<start+groupSize; card++){
                if(!freq.containsKey(card)){
                    return false;
                }
                freq.put(card, freq.get(card)-1);
                if(freq.get(card) == 0){
                    freq.remove(card);
                    if(card!=minHeap.peek()){
                        return false;
                    }
                    minHeap.poll();
                }
            }
        }
        return true;
    }

    public boolean isNStraightHandOptimized(int[] hand, int groupSize) {
        int n = hand.length;
        if(n%groupSize!=0) return false;

        TreeMap<Integer, Integer> map = new TreeMap<>();
        for(int card: hand){
            map.put(card, map.getOrDefault(card, 0) + 1);
        }

        while(!map.isEmpty()){
            int curr = map.firstKey();

            for (int i = 0; i < groupSize; i++) {
                if(!map.containsKey(curr + i)){
                    return false;
                }
                map.put(curr+i, map.get(curr+i)-1);
                if(map.get(curr+i) == 0){
                    map.remove(curr + i);
                }
            }
        }
        return true;
    }
}
