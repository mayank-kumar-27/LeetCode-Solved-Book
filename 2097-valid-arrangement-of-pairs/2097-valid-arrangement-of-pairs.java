class Solution {
    public int[][] validArrangement(int[][] p) {
        Map<Integer, Deque<Integer>> g = new HashMap<>();
        Map<Integer, Integer> d = new HashMap<>();
        for (int[] e : p) {
            g.computeIfAbsent(e[0], k -> new ArrayDeque<>()).add(e[1]);
            d.merge(e[0], 1, Integer::sum);
            d.merge(e[1], -1, Integer::sum);
        }
        int s = p[0][0];
        for (int k : d.keySet()) if (d.get(k) == 1) { s = k; break; }
        List<Integer> r = new ArrayList<>();
        Deque<Integer> t = new ArrayDeque<>();
        t.push(s);
        while (!t.isEmpty()) {
            Deque<Integer> q = g.get(t.peek());
            if (q != null && !q.isEmpty()) t.push(q.poll());
            else r.add(t.pop());
        }
        Collections.reverse(r);
        int[][] a = new int[r.size() - 1][];
        for (int i = 1; i < r.size(); i++) a[i - 1] = new int[]{r.get(i - 1), r.get(i)};
        return a;
    }
}