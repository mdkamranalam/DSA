class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>(n);

        for (int i = 0; i < n; i++) {
            map.put(nums[i], i);
        }

        for (var op : operations) {
            int x = op[0];
            int y = op[1];
            nums[map.get(x)] = y;
            map.put(y, map.get(x));
        }

        return nums;
    }
}

// Time Complexity: O(n + m)
// Space Complexity: O(n)