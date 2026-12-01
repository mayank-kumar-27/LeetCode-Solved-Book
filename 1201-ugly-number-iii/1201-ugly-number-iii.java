class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long x = a, y = b, z = c, p = l(x, y), q = l(y, z), r = l(x, z), s = l(p, z), i = 1, j = 2000000000;
        while (i < j) {
            long m = (i + j) / 2;
            if (m/x + m/y + m/z - m/p - m/q - m/r + m/s < n) i = m + 1;
            else j = m;
        }
        return (int) i;
    }
    long g(long a, long b) { return b == 0 ? a : g(b, a % b); }
    long l(long a, long b) { return a / g(a, b) * b; }
}