import java.util.LinkedHashMap;

public class LRU {
    public static void lruPageReplacement(int[] pages, int capacity) {
        LinkedHashMap<Integer, Integer> cache = new LinkedHashMap<>(capacity, 0.75f, true);
        int pageFaults = 0;

        for (int page : pages) {
            if (!cache.containsKey(page)) {
                pageFaults++;

                if (cache.size() == capacity) {
                    int lruPage = cache.keySet().iterator().next();
                    cache.remove(lruPage);
                }
            }
            cache.put(page, 1);
            System.out.println(cache.keySet());
        }

        System.out.println("Total Page Faults: " + pageFaults);
    }
}
