class Solution {
    public int numMatchingSubseq(String s, String[] words) {
        List<int[]>[] buckets = new ArrayList[26];

        for (int i = 0; i < 26; i++) {
            buckets[i] = new ArrayList<>();
        }

        // Store each word with its current character index
        for (int i = 0; i < words.length; i++) {
            buckets[words[i].charAt(0) - 'a'].add(new int[]{i, 0});
        }

        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            int ch = s.charAt(i) - 'a';

            List<int[]> current = buckets[ch];
            buckets[ch] = new ArrayList<>();

            for (int[] word : current) {
                int wordIndex = word[0];
                int pos = word[1] + 1;

                if (pos == words[wordIndex].length()) {
                    count++;
                } else {
                    int nextChar = words[wordIndex].charAt(pos) - 'a';
                    buckets[nextChar].add(new int[]{wordIndex, pos});
                }
            }
        }

        return count;
    }
}