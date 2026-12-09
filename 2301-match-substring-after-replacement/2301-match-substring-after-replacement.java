class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character, Set<Character>> mp = new HashMap<>();
        for (char[] p : mappings)
            mp.computeIfAbsent(p[0], k -> new HashSet<>()).add(p[1]);

        for (int i = 0; i <= s.length() - sub.length(); i++) {
            int j = 0;
            for (; j < sub.length(); j++) {
                char a = sub.charAt(j), b = s.charAt(i + j);
                if (a != b && !mp.getOrDefault(a, Collections.emptySet()).contains(b))
                    break;
            }
            if (j == sub.length()) return true;
        }
        return false;
    }
}