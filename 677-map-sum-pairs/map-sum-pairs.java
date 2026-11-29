import java.util.HashMap;
import java.util.Map;

class MapSum {
    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        int sum;
    }

    private final TrieNode root = new TrieNode();
    private final Map<String, Integer> values = new HashMap<>();

    public MapSum() {
    }

    public void insert(String key, int val) {
        int diff = val - values.getOrDefault(key, 0);
        values.put(key, val);

        TrieNode node = root;
        node.sum += diff;

        for (int i = 0; i < key.length(); i++) {
            int index = key.charAt(i) - 'a';

            if (node.children[index] == null) {
                node.children[index] = new TrieNode();
            }

            node = node.children[index];
            node.sum += diff;
        }
    }

    public int sum(String prefix) {
        TrieNode node = root;

        for (int i = 0; i < prefix.length(); i++) {
            node = node.children[prefix.charAt(i) - 'a'];

            if (node == null) {
                return 0;
            }
        }

        return node.sum;
    }
}