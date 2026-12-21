class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }

        int[] window = new int[128];
        int left = 0;
        int max = 0;
        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            left = Math.max(window[ch], left);
            max = Math.max(max, right - left + 1);
            window[ch] = right + 1;
        }
        return max;
    }
}