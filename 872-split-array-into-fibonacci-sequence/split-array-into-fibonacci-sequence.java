
import java.util.*;

class Solution {
    public List<Integer> splitIntoFibonacci(String num) {
        List<Integer> result = new ArrayList<>();
        int n = num.length();

        // Try the first number
        for (int i = 1; i <= Math.min(10, n - 2); i++) {

            if (num.charAt(0) == '0' && i > 1) {
                break;
            }

            long first = Long.parseLong(num.substring(0, i));

            if (first > Integer.MAX_VALUE) {
                break;
            }

            // Try the second number
            for (int j = i + 1; j < n; j++) {

                int secondLength = j - i;

                if (secondLength > 10) {
                    break;
                }

                if (num.charAt(i) == '0' && secondLength > 1) {
                    break;
                }

                long second = Long.parseLong(num.substring(i, j));

                if (second > Integer.MAX_VALUE) {
                    break;
                }

                result.clear();
                result.add((int) first);
                result.add((int) second);

                int k = j;
                long a = first;
                long b = second;

                // Match all remaining Fibonacci numbers
                while (k < n) {
                    long sum = a + b;

                    if (sum > Integer.MAX_VALUE) {
                        break;
                    }

                    String expected = String.valueOf(sum);

                    if (!num.startsWith(expected, k)) {
                        break;
                    }

                    result.add((int) sum);

                    k += expected.length();
                    a = b;
                    b = sum;
                }

                if (k == n && result.size() >= 3) {
                    return result;
                }
            }
        }

        return new ArrayList<>();
    }
}
