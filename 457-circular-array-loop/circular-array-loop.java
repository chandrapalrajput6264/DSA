
class Solution {
    public boolean circularArrayLoop(int[] nums) {
        int n = nums.length;

        for (int i = 0; i < n; i++) {

            if (nums[i] == 0) {
                continue;
            }

            boolean forward = nums[i] > 0;

            int slow = i;
            int fast = i;

            // Floyd's cycle detection
            while (true) {
                slow = nextIndex(nums, slow, forward);

                if (slow == -1) {
                    break;
                }

                fast = nextIndex(nums, fast, forward);

                if (fast == -1) {
                    break;
                }

                fast = nextIndex(nums, fast, forward);

                if (fast == -1) {
                    break;
                }

                if (slow == fast) {
                    return true;
                }
            }

            // Mark only elements having the same direction
            int current = i;

            while (nums[current] != 0 &&
                   (nums[current] > 0) == forward) {

                int next = (current + nums[current]) % n;

                if (next < 0) {
                    next += n;
                }

                nums[current] = 0;

                if (next == current) {
                    break;
                }

                current = next;
            }
        }

        return false;
    }

    private int nextIndex(int[] nums, int index, boolean forward) {
        int n = nums.length;

        if (nums[index] == 0 ||
            (nums[index] > 0) != forward) {
            return -1;
        }

        int next = (index + nums[index]) % n;

        if (next < 0) {
            next += n;
        }

        // Reject self-loop
        if (next == index) {
            return -1;
        }

        return next;
    }
}
