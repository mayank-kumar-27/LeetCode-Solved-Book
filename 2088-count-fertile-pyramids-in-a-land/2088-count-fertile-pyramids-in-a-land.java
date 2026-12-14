class Solution {
    public int countPyramids(int[][] g) {
        return c(g, true) + c(g, false);
    }

    int c(int[][] g, boolean u) {
        int m = g.length, n = g[0].length, t = 0;
        int[] p = g[u ? m - 1 : 0].clone(), q = new int[n], x;
        for (int k = 1; k < m; k++) {
            int[] r = g[u ? m - 1 - k : k];
            for (int j = 0; j < n; j++) {
                if (r[j] == 0 || j == 0 || j == n - 1) q[j] = r[j];
                else {
                    q[j] = 1 + Math.min(p[j - 1], Math.min(p[j], p[j + 1]));
                    t += q[j] - 1;
                }
            }
            x = p; p = q; q = x;
        }
        return t;
    }
}