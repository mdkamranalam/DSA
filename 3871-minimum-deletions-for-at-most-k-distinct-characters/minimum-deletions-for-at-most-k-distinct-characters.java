class Solution {
    public int minDeletion(String s, int k) {
        int[] count = new int[26];
        for (char ch : s.toCharArray()) {
            count[ch - 'a']++;
        }

        Arrays.sort(count);
        int ans = 0;
        for (int i = 0; i + k < 26; i++) {
            ans += count[i];
        }
        return ans;
    }
}