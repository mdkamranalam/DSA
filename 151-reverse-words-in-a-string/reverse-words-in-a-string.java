class Solution {
    // Approach 4
    // Time Complexity: O(n)
    // Space Complexity: O(n)
    public String reverseWords(String s) {
        List<String> words = new ArrayList<>();
        int n = s.length();
        for (int i = 0; i < n;) {
            while (i < n && s.charAt(i) == ' ') {
                i++;
            }
            if (i < n) {
                StringBuilder sb = new StringBuilder();
                int j = i;
                while (j < n && s.charAt(j) != ' ') {
                    sb.append(s.charAt(j++));
                }
                words.add(sb.toString());
                i = j;
            }
        }
        Collections.reverse(words);
        return String.join(" ", words);
    }

    // Approach 3
    // Time Complexity: O(n)
    // Space Complexity: O(n)
    // public String reverseWords(String s) {
    //     List<String> words = Arrays.asList(s.trim().split("\\s+"));
    //     Collections.reverse(words);
    //     return String.join(" ", words);
    // }

    // Approach 2
    // Time Complexity: O(n)
    // Space Complexity: O(n)
    // public String reverseWords(String s) {
    //     int l = 0;
    //     int r = s.length() - 1;

    //     while (l < s.length()) {
    //         if (s.charAt(l) == ' ') {
    //             l++;
    //         } else {
    //             break;
    //         }
    //     }

    //     while (r >= 0) {
    //         if (s.charAt(r) == ' ') {
    //             r--;
    //         } else {
    //             break;
    //         }
    //     }

    //     StringBuilder sb = new StringBuilder();

    //     while (l <= r) {
    //         if (s.charAt(l) != ' ') {
    //             sb.append(s.charAt(l));
    //             l++;
    //         } else if (s.charAt(l) == ' ') {
    //             if (sb.charAt(sb.length() - 1) != ' ') {
    //                 sb.append(' ');
    //                 l++;
    //             } else {
    //                 l++;
    //             }
    //         }
    //     }

    //     int i = 0;
    //     int j = sb.length() - 1;

    //     while (i < j) {
    //         char temp = sb.charAt(i);
    //         sb.setCharAt(i, sb.charAt(j));
    //         sb.setCharAt(j, temp);

    //         i++;
    //         j--;
    //     }

    //     int start = 0;
    //     int end = 0;
    //     while (start < sb.length()) {
    //         while (end < sb.length() && sb.charAt(end) != ' ') {
    //             end++;
    //         }

    //         int p1 = start;
    //         int p2 = end - 1;

    //         while (p1 < p2) {
    //             char temp = sb.charAt(p1);
    //             sb.setCharAt(p1, sb.charAt(p2));
    //             sb.setCharAt(p2, temp);

    //             p1++;
    //             p2--;
    //         }

    //         start = end + 1;
    //         end = start;
    //     }

    //     return sb.toString();
    // }

    // Approach 1
    // Time Complexity: O(n)
    // Space Complexity: O(n)
    // public String reverseWords(String s) {
    //     String trim = s.trim();
    //     String[] arr = trim.split("\\s+");
    //     int i = 0;
    //     int j = arr.length - 1;
    //     while (i < j) {
    //         String temp = arr[i];
    //         arr[i] = arr[j];
    //         arr[j] = temp;

    //         i++;
    //         j--;
    //     }

    //     return String.join(" ", arr);
    // }
}