class Solution {
    public int minimumAverageDifference(int[] a) {
        int n = a.length, r = 0;
        long t = 0, s = 0, m = Long.MAX_VALUE;
        for (int x : a) t += x;
        for (int i = 0; i < n; i++) {
            s += a[i];
            long l = s / (i + 1);
            long h = i == n - 1 ? 0 : (t - s) / (n - i - 1);
            long d = Math.abs(l - h);
            if (d < m) {
                m = d;
                r = i;
            }
        }
        return r;
    }
}