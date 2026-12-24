import java.util.*;

class Solution {
    public List<String> findAndReplacePattern(String[] words, String pattern) {
        List<String> result = new ArrayList<>();

        for (String word : words) {
            int[] map1 = new int[26];
            int[] map2 = new int[26];

            boolean match = true;

            for (int i = 0; i < pattern.length(); i++) {
                int p = pattern.charAt(i) - 'a';
                int w = word.charAt(i) - 'a';

                if (map1[p] == 0 && map2[w] == 0) {
                    map1[p] = w + 1;
                    map2[w] = p + 1;
                } else if (map1[p] != w + 1 || map2[w] != p + 1) {
                    match = false;
                    break;
                }
            }

            if (match) {
                result.add(word);
            }
        }

        return result;
    }
}