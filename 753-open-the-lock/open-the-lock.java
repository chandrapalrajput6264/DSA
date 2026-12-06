class Solution {
    public int openLock(String[] deadends, String target) {
        Set<String> dead = new HashSet<>(Arrays.asList(deadends));

        if (dead.contains("0000")) return -1;
        if (target.equals("0000")) return 0;

        Set<String> start = new HashSet<>();
        Set<String> end = new HashSet<>();

        start.add("0000");
        end.add(target);

        Set<String> visited = new HashSet<>();
        visited.add("0000");
        visited.add(target);

        int turns = 0;

        while (!start.isEmpty() && !end.isEmpty()) {

            if (start.size() > end.size()) {
                Set<String> temp = start;
                start = end;
                end = temp;
            }

            Set<String> nextLevel = new HashSet<>();

            for (String current : start) {
                char[] arr = current.toCharArray();

                for (int i = 0; i < 4; i++) {
                    char original = arr[i];

                    for (int d = -1; d <= 1; d += 2) {
                        int digit = (original - '0' + d + 10) % 10;
                        arr[i] = (char) ('0' + digit);

                        String next = new String(arr);

                        if (end.contains(next)) {
                            return turns + 1;
                        }

                        if (!dead.contains(next) && visited.add(next)) {
                            nextLevel.add(next);
                        }
                    }

                    arr[i] = original;
                }
            }

            start = nextLevel;
            turns++;
        }

        return -1;
    }
}