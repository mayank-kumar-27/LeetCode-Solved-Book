class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] d = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                d[Math.max(0, i - v)] += 1;
                d[Math.min(n, i + v + 1)] -= 1;
            }
        }
        d[n] += 1;
        int il = 0, len = 0;
        int r = 0;
        for (int i = 0; i <= n; i++) {
            il += d[i];
            if (il > 0) {
                r += (len + 2) / 3;
                len = 0;
            } else len++;
        } return r;
    }
}