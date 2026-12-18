class Solution {
    public long minimumCost(int[] a, int[] b, int k) {
        int n = a.length;
        long[] p = new long[n + 1], c = new long[n + 1], d = new long[n + 1];
        for (int i = 0; i < n; i++) {
            p[i + 1] = p[i] + a[i];
            c[i + 1] = c[i] + b[i];
        }
        java.util.Arrays.fill(d, Long.MAX_VALUE);
        d[0] = 0;
        for (int i = 1; i <= n; i++)
            for (int j = 0; j < i; j++)
                d[i] = Math.min(d[i], d[j] + p[i] * (c[i] - c[j]) + k * (c[n] - c[j]));
        return d[n];
    }
}