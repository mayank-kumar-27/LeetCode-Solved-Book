class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] p = new int[26];
        long r = 0;
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            r += (long) (i + 1 - p[c]) * (n - i);
            p[c] = i + 1;
        } return r;
    }
}