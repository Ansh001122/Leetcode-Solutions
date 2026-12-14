class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;

        // 1. Upright pyramids: apex at (r, c), expanding downward
        int[][] up = new int[m][n];
        for (int c = 0; c < n; c++) {
            up[m - 1][c] = grid[m - 1][c];
        }
        for (int r = m - 2; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    int left = (c > 0) ? up[r + 1][c - 1] : 0;
                    int mid = up[r + 1][c];
                    int right = (c + 1 < n) ? up[r + 1][c + 1] : 0;
                    up[r][c] = 1 + Math.min(left, Math.min(mid, right));
                    if (up[r][c] > 1) {
                        total += up[r][c] - 1;
                    }
                }
            }
        }

        // 2. Inverse pyramids: apex at (r, c), expanding upward
        int[][] down = new int[m][n];
        for (int c = 0; c < n; c++) {
            down[0][c] = grid[0][c];
        }
        for (int r = 1; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    int left = (c > 0) ? down[r - 1][c - 1] : 0;
                    int mid = down[r - 1][c];
                    int right = (c + 1 < n) ? down[r - 1][c + 1] : 0;
                    down[r][c] = 1 + Math.min(left, Math.min(mid, right));
                    if (down[r][c] > 1) {
                        total += down[r][c] - 1;
                    }
                }
            }
        }

        return total;
    }
}