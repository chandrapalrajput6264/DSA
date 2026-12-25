import java.util.*;

class Solution {
    public List<String> wordSubsets(String[] words1, String[] words2) {
        int[] required = new int[26];

        // Calculate maximum character frequencies required
        for (String word : words2) {
            int[] freq = new int[26];

            for (char c : word.toCharArray()) {
                freq[c - 'a']++;
            }

            for (int i = 0; i < 26; i++) {
                required[i] = Math.max(required[i], freq[i]);
            }
        }

        List<String> result = new ArrayList<>();

        // Check every word in words1
        for (String word : words1) {
            int[] freq = new int[26];

            for (char c : word.toCharArray()) {
                freq[c - 'a']++;
            }

            boolean universal = true;

            for (int i = 0; i < 26; i++) {
                if (freq[i] < required[i]) {
                    universal = false;
                    break;
                }
            }

            if (universal) {
                result.add(word);
            }
        }

        return result;
    }
}