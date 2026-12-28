class Solution {
    public int nthUglyNumber(int n) {
        long[] dp = new long[n];

        dp[0] = 1;

        int p2 = 0, p3 = 0, p5 = 0;

        for (int i = 1; i < n; i++) {
            long a = dp[p2] * 2;
            long b = dp[p3] * 3;
            long c = dp[p5] * 5;

            long next = Math.min(a, Math.min(b, c));

            dp[i] = next;

            if (next == a) p2++;
            if (next == b) p3++;
            if (next == c) p5++;
        }

        return (int) dp[n - 1];
    }
}