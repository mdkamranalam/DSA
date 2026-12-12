class Solution {
    public long maxProduct(int[] nums) {
        int m1 = Integer.MIN_VALUE;
        int m2 = Integer.MIN_VALUE;

        int s1 = Integer.MAX_VALUE;
        int s2 = Integer.MAX_VALUE;

        for (int data : nums) {
            if (m1 < data) {
                m2 = m1;
                m1 = data;
            } else if (m2 < data) {
                m2 = data;
            }
            if (s1 > data) {
                s2 = s1;
                s1 = data;
            } else if (s2 > data)
                s2 = data;
        }
        long pro1 = (long) s1 * s2 * 100000;
        long pro2 = (long) m1 * m2 * 100000;
        long pro3 = (long) s1 * m1 * -100000;
        return Math.max(Math.max(pro1, pro2), pro3);
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)