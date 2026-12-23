class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }

        int[] target = new int[26];
        int[] window = new int[26];
        int frameSize = s1.length();

        for (int i = 0; i < frameSize; i++) {
            target[s1.charAt(i) - 'a']++;
        }

        int left = 0;
        for (int right = 0; right < s2.length(); right++) {
            window[s2.charAt(right) - 'a']++;
            if (right - left + 1 > frameSize) {
                window[s2.charAt(left) - 'a']--;
                left++;
            }
            if (right - left + 1 == frameSize && Arrays.equals(window, target)) {
                return true;
            }
        }
        return false;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)