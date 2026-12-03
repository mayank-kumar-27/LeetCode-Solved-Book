class Solution {
    public int[] sortItems(int n, int m, int[] g, List<List<Integer>> b) {
        for (int i = 0; i < n; i++) if (g[i] < 0) g[i] = m++;
        List<Integer>[] a = new List[n], c = new List[m], l = new List[m];
        Arrays.setAll(a, z -> new ArrayList<>());
        Arrays.setAll(c, z -> new ArrayList<>());
        Arrays.setAll(l, z -> new ArrayList<>());
        int[] x = new int[n], y = new int[m];

        for (int i = 0; i < n; i++)
            for (int p : b.get(i)) {
                a[p].add(i);
                x[i]++;
                if (g[p] != g[i]) {
                    c[g[p]].add(g[i]);
                    y[g[i]]++;
                }
            }

        int[] s = f(a, x), t = f(c, y);
        if (s == null || t == null) return new int[0];

        for (int v : s) l[g[v]].add(v);
        int[] r = new int[n];
        int k = 0;
        for (int u : t) for (int v : l[u]) r[k++] = v;
        return r;
    }

    private int[] f(List<Integer>[] a, int[] d) {
        int n = a.length, h = 0, e = 0;
        int[] q = new int[n];

        for (int i = 0; i < n; i++) if (d[i] == 0) q[e++] = i;
        while (h < e) for (int v : a[q[h++]]) if (--d[v] == 0) q[e++] = v;
        return e == n ? q : null;
    }
}