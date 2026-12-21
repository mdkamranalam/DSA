class Solution {
    private String s1, s2;
    private int n1, n2;
    private Set<Long> visited;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n1 = s1.length();
        this.n2 = s2.length();
        this.visited = new HashSet<>();
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n1 && j == n2) {
            return diff == 0;
        }

        // Pack (i, j, diff + 1000) into a single long key.
        // Max possible |diff| is < 1000 since consecutive digits <= 3 and lengths <= 40.
        long key = (((long) i * 45 + j) * 2005L) + (diff + 1000);
        if (!visited.add(key)) {
            return false;
        }

        // 1. Expand numeric run on s1
        if (i < n1 && Character.isDigit(s1.charAt(i))) {
            int end = i;
            while (end < n1 && Character.isDigit(s1.charAt(end))) {
                end++;
            }
            for (int val : parseSplits(s1, i, end)) {
                if (dfs(end, j, diff + val)) {
                    return true;
                }
            }
            return false;
        }

        // 2. Expand numeric run on s2
        if (j < n2 && Character.isDigit(s2.charAt(j))) {
            int end = j;
            while (end < n2 && Character.isDigit(s2.charAt(end))) {
                end++;
            }
            for (int val : parseSplits(s2, j, end)) {
                if (dfs(i, end, diff - val)) {
                    return true;
                }
            }
            return false;
        }

        // 3. Both are at letters (or end of string)
        if (diff == 0) {
            if (i < n1 && j < n2 && s1.charAt(i) == s2.charAt(j)) {
                return dfs(i + 1, j + 1, 0);
            }
            return false;
        }

        if (diff < 0 && i < n1) {
            return dfs(i + 1, j, diff + 1);
        }

        if (diff > 0 && j < n2) {
            return dfs(i, j + 1, diff - 1);
        }

        return false;
    }

    private List<Integer> parseSplits(String s, int start, int end) {
        List<Integer> res = new ArrayList<>();
        int len = end - start;
        // Full number
        res.add(Integer.parseInt(s.substring(start, end)));
        // All valid partitions of up to 3 consecutive digits
        if (len == 2) {
            res.add((s.charAt(start) - '0') + (s.charAt(start + 1) - '0'));
        } else if (len == 3) {
            int d0 = s.charAt(start) - '0';
            int d1 = s.charAt(start + 1) - '0';
            int d2 = s.charAt(start + 2) - '0';
            res.add(d0 + d1 + d2);
            res.add((d0 * 10 + d1) + d2);
            res.add(d0 + (d1 * 10 + d2));
        }
        return res;
    }
}