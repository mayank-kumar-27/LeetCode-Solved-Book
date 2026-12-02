class Solution {
    int[] p;

    int f(int x) {
        while (p[x] != x) {
            p[x] = p[p[x]];
            x = p[x];
        }
        return x;
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        p = new int[n];
        for (int i = 0; i < n; i++) p[i] = i;

        for (List<Integer> e : pairs) {
            int a = f(e.get(0)), b = f(e.get(1));
            if (a != b) p[a] = b;
        }

        int[][] c = new int[n][];
        for (int i = 0; i < n; i++) {
            int r = f(i);
            if (c[r] == null) c[r] = new int[26];
            c[r][s.charAt(i) - 'a']++;
        }

        int[] k = new int[n];
        char[] o = new char[n];
        for (int i = 0; i < n; i++) {
            int r = f(i);
            while (c[r][k[r]] == 0) k[r]++;
            c[r][k[r]]--;
            o[i] = (char) ('a' + k[r]);
        }
        return new String(o);
    }
}