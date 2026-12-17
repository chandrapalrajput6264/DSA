
class Solution {
    public String findReplaceString(String s, int[] indices,
                                    String[] sources, String[] targets) {

        int n = s.length();
        int[] replaceAt = new int[n];

        java.util.Arrays.fill(replaceAt, -1);

        // Check all replacements using the original string
        for (int i = 0; i < indices.length; i++) {
            int index = indices[i];

            if (s.startsWith(sources[i], index)) {
                replaceAt[index] = i;
            }
        }

        StringBuilder result = new StringBuilder();

        // Build the final string
        for (int i = 0; i < n; ) {
            int operation = replaceAt[i];

            if (operation != -1) {
                result.append(targets[operation]);
                i += sources[operation].length();
            } else {
                result.append(s.charAt(i));
                i++;
            }
        }

        return result.toString();
    }
}
