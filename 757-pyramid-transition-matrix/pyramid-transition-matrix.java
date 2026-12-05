class Solution {
    public boolean pyramidTransition(String bottom, List<String> allowed) {
        int[][] map = new int[6][6];

        // Store possible top blocks using bitmasks
        for (String s : allowed) {
            int a = s.charAt(0) - 'A';
            int b = s.charAt(1) - 'A';
            int c = s.charAt(2) - 'A';

            map[a][b] |= (1 << c);
        }

        return build(bottom, map);
    }

    private boolean build(String row, int[][] map) {
        if (row.length() == 1) {
            return true;
        }

        return generate(row, 0, new StringBuilder(), map);
    }

    private boolean generate(String row, int index,
                             StringBuilder next, int[][] map) {
        if (index == row.length() - 1) {
            return build(next.toString(), map);
        }

        int a = row.charAt(index) - 'A';
        int b = row.charAt(index + 1) - 'A';

        int mask = map[a][b];

        while (mask != 0) {
            int bit = mask & -mask;
            mask -= bit;

            next.append((char) ('A' + Integer.numberOfTrailingZeros(bit)));

            if (generate(row, index + 1, next, map)) {
                return true;
            }

            next.setLength(next.length() - 1);
        }

        return false;
    }
}