class Solution {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int m = heights.length, n = heights[0].length;
        boolean[][] pacific = new boolean[m][n];
        boolean[][] atlantic = new boolean[m][n];

        for (int r = 0; r < m; r++) {
            dfs(heights, r, 0, pacific);      
            dfs(heights, r, n - 1, atlantic); 
        }
        for (int c = 0; c < n; c++) {
            dfs(heights, 0, c, pacific);       
            dfs(heights, m - 1, c, atlantic); 
        }

        List<List<Integer>> result = new ArrayList<>();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (pacific[r][c] && atlantic[r][c]) {
                    result.add(List.of(r, c));
                }
            }
        }
        return result;
    }

    private void dfs(int[][] heights, int r, int c, boolean[][] visited) {
        if (visited[r][c]) return;
        visited[r][c] = true;

        for (int[] d : DIRS) {
            int nr = r + d[0], nc = c + d[1];
            if (nr < 0 || nr >= heights.length || nc < 0 || nc >= heights[0].length) continue;
            if (heights[nr][nc] < heights[r][c]) continue; 
            dfs(heights, nr, nc, visited);
        }
    }
}