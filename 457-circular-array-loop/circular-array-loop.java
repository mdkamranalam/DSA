class Solution {
    private int n;
    private int[] nums;

    public boolean circularArrayLoop(int[] nums) {
        this.n = nums.length;
        this.nums = nums;

        for (int i = 0; i < n; ++i) {
            if (nums[i] == 0) {
                continue;
            }

            boolean isForward = nums[i] > 0;
            int slow = i;
            int fast = i;

            while (true) {
                slow = getNext(slow, isForward);
                if (slow == -1)
                    break;

                fast = getNext(fast, isForward);
                if (fast == -1)
                    break;

                fast = getNext(fast, isForward);
                if (fast == -1)
                    break;

                if (slow == fast) {
                    return true;
                }
            }

            int j = i;
            while (nums[j] != 0 && (nums[j] > 0) == isForward) {
                int nextIdx = next(j);
                nums[j] = 0;
                j = nextIdx;
            }
        }

        return false;
    }

    private int getNext(int curr, boolean isForward) {
        if (nums[curr] == 0 || (nums[curr] > 0) != isForward) {
            return -1;
        }
        int nextIdx = next(curr);
        if (nextIdx == curr) {
            return -1;
        }
        return nextIdx;
    }

    private int next(int i) {
        return (i + nums[i] % n + n) % n;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)