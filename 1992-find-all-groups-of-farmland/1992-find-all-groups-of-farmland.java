class Solution {
    public int[][] findFarmland(int[][] land) {
        int n = land.length, m = land[0].length;
        List<int[]> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (land[i][j] == 1) {
                    int x = i, y = j;
                    while (x < n && land[x][j] == 1) x++;
                    while (y < m && land[i][y] == 1) y++;
                    ans.add(new int[]{i, j, x - 1, y - 1});
                    for (int a = i; a < x; a++) for (int b = j; b < y; b++) land[a][b] = 0;
                }
            }
        } return ans.toArray(new int[0][]);
    }
}