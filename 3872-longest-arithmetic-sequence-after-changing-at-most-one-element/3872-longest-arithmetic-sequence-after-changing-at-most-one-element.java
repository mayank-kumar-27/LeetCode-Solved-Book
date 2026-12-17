class Solution {
    public int longestArithmetic(int[] a) {
        int n = a.length, m = 0, p = 0;
        if (n < 3) return n;
        int[] r = new int[n];
        r[n - 1] = 1;
        r[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--)
            r[i] = a[i + 1] - a[i] == a[i + 2] - a[i + 1] ? r[i + 1] + 1 : 2;

        for (int i = 0; i < n; i++) {
            m = Math.max(m, p + 1);
            if (i < n - 1) m = Math.max(m, r[i + 1] + 1);
            if (i > 0 && i < n - 1) {
                int s = a[i + 1] - a[i - 1], d = s / 2;
                if (s % 2 == 0) {
                    int x = i > 1 && a[i - 1] - a[i - 2] == d ? p : 1;
                    int y = i < n - 2 && a[i + 2] - a[i + 1] == d ? r[i + 1] : 1;
                    m = Math.max(m, x + y + 1);
                }
            }
            p = i > 1 && a[i] - a[i - 1] == a[i - 1] - a[i - 2] ? p + 1 : Math.min(i + 1, 2);
        }
        return m;
    }
}