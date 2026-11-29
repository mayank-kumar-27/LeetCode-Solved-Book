class Solution {
    int[] p;
    int f(int x) {
        return p[x] == x ? x : (p[x] = f(p[x]));
    }
    public boolean[] friendRequests(int n, int[][] r, int[][] q) {
        p = new int[n];
        for (int i = 0; i < n; i++) p[i] = i;
        boolean[] a = new boolean[q.length];
        for (int i = 0; i < q.length; i++) {
            int u = f(q[i][0]), v = f(q[i][1]);
            boolean k = true;
            if (u != v)
                for (int[] e : r) {
                    int x = f(e[0]), y = f(e[1]);
                    if (x == u && y == v || x == v && y == u) { k = false; break; }
                }
            if (k) { p[u] = v; a[i] = true; }
        } return a;
    }
}