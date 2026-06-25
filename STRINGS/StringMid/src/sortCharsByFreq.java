import java.util.*;

public class sortCharsByFreq {
    public String frequencySort(String s){
        Map<Character, Integer> freqMap = new HashMap<>();
        for(int i =0; i<s.length(); i++){
            char ch = s.charAt(i);
            freqMap.put(ch, freqMap.getOrDefault(ch, 0)+1);
        }
        PriorityQueue<Character> pq = new PriorityQueue<>((a,b) -> freqMap.get(b)- freqMap.get(a));
        pq.addAll(freqMap.keySet());
        StringBuilder ans = new StringBuilder();
        while(!pq.isEmpty()){
            char ch = pq.poll();
            int freq = freqMap.get(ch);
            for(int i =0;  i<freq; i++){
                ans.append(ch);
            }
        }
        return ans.toString();
    }
}
