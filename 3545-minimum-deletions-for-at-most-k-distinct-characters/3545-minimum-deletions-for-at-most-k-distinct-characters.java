class Solution {
    public int minDeletion(String s, int k) {
        int[] c = new int[26];
        for (int i = 0; i < s.length(); i++) c[s.charAt(i) - 'a']++;
        Arrays.sort(c);
        int r = 0;
        for (int i = 0; i < 26 - k; i++) r += c[i];
        return r;
    }
}