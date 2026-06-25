//https://leetcode.com/problems/fruit-into-baskets/description/

import java.util.HashMap;
import java.util.Map;

public class fruitBasket {
    public int totalFruit(int[] tree){
        int left =0, maxLen = 0;
        Map<Integer, Integer> freq = new HashMap<>();
        for(int right = 0; right<tree.length; right++){
            //add current fruit
            freq.put(tree[right], freq.getOrDefault(tree[right],0)+1);
            //freq.getOrDefault(fruits[right], 0) means:
            //→ if the fruit already exists in map, use its count.
            //→ else, assume 0 and then add 1.

            // more than 2 types in map, move left
            if(freq.size()>2){
                freq.put(tree[left], freq.get(tree[left]) -1);
                /*fruits[left] → the fruit type at the leftmost position in the window.
                freq.get(fruits[left]) → how many of this fruit type are currently inside the window.
                freq.get(fruits[left]) - 1 → we are saying: “One fruit of this type is leaving the window, so decrease its count by 1.”*/
                if(freq.get(tree[left])==0){
                    freq.remove(tree[left]);
                } // count is 0 remove fruit from map
                left++;
            }
            maxLen = Math.max(maxLen, right-left+1);

        }
        return maxLen;
    }
    public int totalFruitO(int[] fruits){
        int maxLen = 0;
        int lastFruit = -1, sLF = -1;
        int currCount = 0;
        int lastFruitStreak = 0;

        for(int fruit: fruits){
            if(fruit == lastFruit || fruit == sLF){
                currCount++;
            } else{
                //reset
                currCount = lastFruitStreak + 1;
            }
            // Update lastFruit streak and fruit types
            if (fruit == lastFruit) {
                lastFruitStreak++;
            } else {
                lastFruitStreak = 1;
                sLF = lastFruit;
                lastFruit = fruit;
            }
            maxLen = Math.max(maxLen, currCount);
        }
        return maxLen;
    }
}
