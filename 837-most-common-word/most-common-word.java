
import java.util.*;

class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
        Set<String> bannedSet = new HashSet<>();
        for (String word : banned) {
            bannedSet.add(word);
        }

        Map<String, Integer> freq = new HashMap<>();

        StringBuilder word = new StringBuilder();
        String answer = "";
        int maxCount = 0;

        for (int i = 0; i <= paragraph.length(); i++) {
            char c = i == paragraph.length() ? ' ' : paragraph.charAt(i);

            if (Character.isLetter(c)) {
                word.append(Character.toLowerCase(c));
            } else if (word.length() > 0) {
                String current = word.toString();

                if (!bannedSet.contains(current)) {
                    int count = freq.getOrDefault(current, 0) + 1;
                    freq.put(current, count);

                    if (count > maxCount) {
                        maxCount = count;
                        answer = current;
                    }
                }

                word.setLength(0);
            }
        }

        return answer;
    }
}
