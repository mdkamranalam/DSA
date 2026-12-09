class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        long windowSum = 0;
        long maxSum = 0;
        Map<Integer, Integer> freq = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int rightVal = nums[i];
            windowSum += rightVal;
            freq.put(rightVal, freq.getOrDefault(rightVal, 0) + 1);

            if (i >= k - 1) {
                if (freq.size() == k) {
                    maxSum = Math.max(maxSum, windowSum);
                }

                int leftVal = nums[i - k + 1];
                windowSum -= leftVal;

                int updatedCount = freq.get(leftVal) - 1;
                if (updatedCount == 0) {
                    freq.remove(leftVal);
                } else {
                    freq.put(leftVal, updatedCount);
                }
            }
        }
        return maxSum;
    }
}

// Time Complexity: O(n) — each element is added and removed from the map once
// Space Complexity: O(k) — the map holds at most k distinct elements at a time