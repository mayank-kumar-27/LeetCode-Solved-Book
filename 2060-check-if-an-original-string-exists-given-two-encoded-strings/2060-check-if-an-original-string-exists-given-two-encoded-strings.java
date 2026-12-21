class Solution {
    int m, n;
    String a, b;
    int[][][] f;

    public boolean possiblyEquals(String s, String t) {
        a = s; b = t; m = s.length(); n = t.length();
        f = new int[m + 1][n + 1][2000];
        return g(0, 0, 0);
    }

    boolean g(int i, int j, int d) {
        if (i == m && j == n) return d == 0;
        int v = f[i][j][d + 1000];
        if (v != 0) return v == 1;
        boolean r = false;
        if (d < 0 || d == 0 && i < m && Character.isDigit(a.charAt(i))) {
            if (i < m) {
                if (Character.isLetter(a.charAt(i))) r = g(i + 1, j, d + 1);
                else for (int k = i, x = 0; k < m && Character.isDigit(a.charAt(k)) && !r; k++) {
                    x = x * 10 + a.charAt(k) - '0';
                    r = g(k + 1, j, d + x);
                }
            }
        } else if (d > 0 || j < n && Character.isDigit(b.charAt(j))) {
            if (j < n) {
                if (Character.isLetter(b.charAt(j))) r = g(i, j + 1, d - 1);
                else for (int k = j, x = 0; k < n && Character.isDigit(b.charAt(k)) && !r; k++) {
                    x = x * 10 + b.charAt(k) - '0';
                    r = g(i, k + 1, d - x);
                }
            }
        } else if (i < m && j < n && a.charAt(i) == b.charAt(j)) {
            r = g(i + 1, j + 1, 0);
        }
        f[i][j][d + 1000] = r ? 1 : 2;
        return r;
    }
}