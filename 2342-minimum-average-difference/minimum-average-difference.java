class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long pre = 0;
        long suf = 0;
        for (int x : nums) {
            suf += x;
        }
        int ans = 0;
        long min = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            pre += nums[i];
            suf -= nums[i];
            long a = pre / (i + 1);
            long b = n - i - 1 == 0 ? 0 : suf / (n - i - 1);
            long t = Math.abs(a - b);
            if (t < min) {
                ans = i;
                min = t;
            }
        }
        return ans;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)