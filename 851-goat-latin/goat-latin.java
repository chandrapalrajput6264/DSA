
class Solution {
    public String toGoatLatin(String sentence) {
        StringBuilder ans = new StringBuilder();
        StringBuilder suffix = new StringBuilder("ma");

        int start = 0;
        int n = sentence.length();

        for (int i = 0; i <= n; i++) {
            if (i == n || sentence.charAt(i) == ' ') {
                char first = sentence.charAt(start);

                if (isVowel(first)) {
                    ans.append(sentence, start, i);
                } else {
                    ans.append(sentence, start + 1, i);
                    ans.append(first);
                }

                ans.append(suffix).append('a');

                suffix.append('a');

                if (i < n) {
                    ans.append(' ');
                }

                start = i + 1;
            }
        }

        return ans.toString();
    }

    private boolean isVowel(char c) {
        c |= 32; // Convert uppercase ASCII letter to lowercase

        return c == 'a' || c == 'e' || c == 'i' ||
               c == 'o' || c == 'u';
    }
}
