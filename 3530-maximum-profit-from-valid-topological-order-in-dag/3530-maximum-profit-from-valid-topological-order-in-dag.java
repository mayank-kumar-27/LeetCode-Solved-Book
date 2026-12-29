class Solution {
    public int maxProfit(int n, int[][] e, int[] s) {
        int[] p = new int[n];
        for (int[] x : e) p[x[1]] |= 1 << x[0];
        int f = (1 << n) - 1;
        int[] d = new int[1 << n];
        Arrays.fill(d, -1);
        d[0] = 0;
        for (int m = 0; m < f; m++) {
            if (d[m] < 0) continue;
            int k = Integer.bitCount(m) + 1;
            for (int i = 0; i < n; i++) {
                if ((m >> i & 1) == 0 && (p[i] & m) == p[i]) {
                    int t = m | 1 << i;
                    d[t] = Math.max(d[t], d[m] + s[i] * k);
                }
            }
        } return d[f];
    }
}