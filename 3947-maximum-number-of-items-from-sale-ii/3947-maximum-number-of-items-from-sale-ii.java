class Solution {
    public int maximumSaleItems(int[][] a, int b) {
        int n = a.length, m = 0, p = Integer.MAX_VALUE, r = 0;
        int[] f = new int[n + 1];

        for (int[] x : a) {
            f[x[0]]++;
            if (x[0] > m) m = x[0];
            if (x[1] < p) p = x[1];
        }

        for (int i = 1; i <= m; i++)
            if (f[i] > 0)
                for (int j = i << 1; j <= m; j += i)
                    f[i] += f[j];

        List<int[]> c = new ArrayList<>();
        for (int[] x : a)
            if (x[1] <= (p << 1)) c.add(x);

        c.sort((x, y) -> Integer.compare(x[1], y[1]));

        for (int[] x : c) {
            if (b < x[1]) break;
            int t = Math.min(f[x[0]] - 1, b / x[1]);
            r += t << 1;
            b -= t * x[1];
        }

        return r + b / p;
    }
}