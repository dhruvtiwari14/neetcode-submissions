class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int max = 0;
        boolean[][] vis = new boolean[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1 && vis[i][j] == false) {
                    int a = dfs(i, j, n, m, vis, grid);
                    max = Math.max(max, a);
                }
            }
        }
        return max;
    }
    int dfs(int i, int j, int n, int m, boolean[][] vis, int[][] grid) {
        if (i < 0 || i >= n || j < 0 || j >= m || vis[i][j] == true || grid[i][j] != 1) {
            return 0;
        }
            vis[i][j] = true;
            int area = 1;//valid cell ka area 1
            area += dfs(i - 1, j, n, m, vis, grid); // top
            area += dfs(i, j + 1, n, m, vis, grid); // right
            area += dfs(i + 1, j, n, m, vis, grid); // bottom
            area += dfs(i, j - 1, n, m, vis, grid); // left
        return area;
        }
    
}