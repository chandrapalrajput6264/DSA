import java.util.*;

class Solution {
    public List<String> topKFrequent(String[] words, int k) {

        // Step 1: Count frequency of each word
        Map<String, Integer> freq = new HashMap<>();

        for (String word : words) {
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }

        // Step 2: Create a min heap
        PriorityQueue<String> pq = new PriorityQueue<>((a, b) -> {
            int fa = freq.get(a);
            int fb = freq.get(b);

            // Lower frequency comes first
            if (fa != fb) {
                return Integer.compare(fa, fb);
            }

            // For equal frequency, reverse alphabetical order
            return b.compareTo(a);
        });

        // Step 3: Keep only the k most frequent words
        for (String word : freq.keySet()) {
            pq.offer(word);

            if (pq.size() > k) {
                pq.poll();
            }
        }

        // Step 4: Extract words in reverse order
        List<String> result = new ArrayList<>();

        while (!pq.isEmpty()) {
            result.add(pq.poll());
        }

        Collections.reverse(result);

        return result;
    }
}