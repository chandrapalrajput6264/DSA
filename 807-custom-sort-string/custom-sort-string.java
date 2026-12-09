class Solution {
    public String customSortString(String order, String s) {
        int[] freq = new int[26];

        // Count character frequencies
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        StringBuilder result = new StringBuilder(s.length());

        // Append characters in custom order
        for (int i = 0; i < order.length(); i++) {
            int idx = order.charAt(i) - 'a';

            while (freq[idx] > 0) {
                result.append(order.charAt(i));
                freq[idx]--;
            }
        }

        // Append characters not present in order
        for (int i = 0; i < 26; i++) {
            while (freq[i] > 0) {
                result.append((char) ('a' + i));
                freq[i]--;
            }
        }

        return result.toString();
    }
}