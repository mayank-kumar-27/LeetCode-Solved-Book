class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> b) {
        boolean[] s = new boolean[101];
        for (int x : b) s[x] ^= true;
        List<Integer> r = new ArrayList<>();
        for (int i = 1; i <= 100; i++) if (s[i]) r.add(i);
        return r;
    }
}