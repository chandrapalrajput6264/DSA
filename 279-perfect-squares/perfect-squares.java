class Solution {
    public int numSquares(int n) {

        // Case 1: n itself is a perfect square
        if (isPerfectSquare(n)) {
            return 1;
        }

        // Case 2: Legendre's three-square theorem
        int temp = n;

        while (temp % 4 == 0) {
            temp /= 4;
        }

        if (temp % 8 == 7) {
            return 4;
        }

        // Case 3: Check whether n is a sum of two squares
        for (int i = 1; i <= n / i; i++) {
            int remaining = n - i * i;

            if (isPerfectSquare(remaining)) {
                return 2;
            }
        }

        // Case 4: Otherwise, three squares are sufficient
        return 3;
    }

    private boolean isPerfectSquare(int num) {
        int root = (int) Math.sqrt(num);
        return root * root == num;
    }
}