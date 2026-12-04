class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        Map<String, String> parent = new HashMap<>();
        Map<String, Integer> rank = new HashMap<>();
        Map<String, String> emailToName = new HashMap<>();

        // Initialize emails and connect emails from the same account
        for (List<String> account : accounts) {
            String name = account.get(0);
            String firstEmail = account.get(1);

            for (int i = 1; i < account.size(); i++) {
                String email = account.get(i);

                parent.putIfAbsent(email, email);
                rank.putIfAbsent(email, 0);
                emailToName.put(email, name);

                union(firstEmail, email, parent, rank);
            }
        }

        // Group emails by their root parent
        Map<String, List<String>> groups = new HashMap<>();

        for (String email : parent.keySet()) {
            String root = find(email, parent);
            groups.computeIfAbsent(root, k -> new ArrayList<>()).add(email);
        }

        // Sort emails and build the answer
        List<List<String>> result = new ArrayList<>();

        for (List<String> emails : groups.values()) {
            Collections.sort(emails);

            List<String> account = new ArrayList<>();
            account.add(emailToName.get(emails.get(0)));
            account.addAll(emails);

            result.add(account);
        }

        return result;
    }

    private String find(String email, Map<String, String> parent) {
        if (!parent.get(email).equals(email)) {
            parent.put(email, find(parent.get(email), parent));
        }

        return parent.get(email);
    }

    private void union(String a, String b,
                       Map<String, String> parent,
                       Map<String, Integer> rank) {

        String rootA = find(a, parent);
        String rootB = find(b, parent);

        if (rootA.equals(rootB)) {
            return;
        }

        if (rank.get(rootA) < rank.get(rootB)) {
            parent.put(rootA, rootB);
        } else if (rank.get(rootA) > rank.get(rootB)) {
            parent.put(rootB, rootA);
        } else {
            parent.put(rootB, rootA);
            rank.put(rootA, rank.get(rootA) + 1);
        }
    }
}