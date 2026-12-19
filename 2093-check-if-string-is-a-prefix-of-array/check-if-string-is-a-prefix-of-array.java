class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for (var word : words) {
            sb.append(word);
            if (sb.length() > s.length()) {
                return false;
            }
            if (sb.length() == s.length()) {
                return s.equals(sb.toString());
            }
        }
        return false;
    }
}