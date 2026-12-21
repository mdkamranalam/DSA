class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }

        Map<Character, Integer> window = new HashMap<>();
        int left = 0;
        int max = 0;
        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            while (window.containsKey(ch)) {
                window.remove(s.charAt(left));
                left++;
            }
            window.put(ch, right);
            max = Math.max(max, right - left + 1);
        }
        return max;
    }
}