class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();
        for (char ch : s.toCharArray()) {
            if (stack.length() > 0 && isContiguous(stack.charAt(stack.length() - 1), ch)) {
                stack.deleteCharAt(stack.length() - 1);
            } else {
                stack.append(ch);
            }
        }
        return stack.toString();
    }

    private boolean isContiguous(char a, char b) {
        int top = Math.abs(a - b);
        return top == 1 || top == 25;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(n)