class Solution {
    private int[] p;
    private int[] rank;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        p = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; ++i) {
            p[i] = i;
        }
        
        int m = requests.length;
        boolean[] ans = new boolean[m];
        
        for (int i = 0; i < m; ++i) {
            int pu = find(requests[i][0]);
            int pv = find(requests[i][1]);
            
            if (pu == pv) {
                ans[i] = true;
            } else {
                boolean ok = true;
                for (int[] r : restrictions) {
                    int px = find(r[0]);
                    int py = find(r[1]);
                    if ((pu == px && pv == py) || (pu == py && pv == px)) {
                        ok = false;
                        break;
                    }
                }
                if (ok) {
                    ans[i] = true;
                    union(pu, pv);
                }
            }
        }
        return ans;
    }

    private int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }

    private void union(int pu, int pv) {
        if (rank[pu] < rank[pv]) {
            p[pu] = pv;
        } else if (rank[pu] > rank[pv]) {
            p[pv] = pu;
        } else {
            p[pv] = pu;
            rank[pu]++;
        }
    }
}
