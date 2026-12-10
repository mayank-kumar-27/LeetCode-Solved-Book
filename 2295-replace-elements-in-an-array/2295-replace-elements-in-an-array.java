class Solution {
    public int[] arrayChange(int[] a, int[][] o) {
        int[] p = new int[1000001];
        for (int i = 0; i < a.length; i++) p[a[i]] = i;
        for (int[] x : o) {
            int i = p[x[0]]; a[i] = x[1]; p[x[1]] = i;
        } return a;
    }
}