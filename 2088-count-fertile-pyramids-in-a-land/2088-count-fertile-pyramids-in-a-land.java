class Solution {
     private int countInvertedPyramids(int[][] original) {
        int rows = original.length;
        int cols = original[0].length;

        int[][] grid = new int[rows][];
        for (int i = 0; i < rows; i++) {
            grid[i] = original[i].clone();
        }

        int result = 0;

        for (int i = 1; i < rows; i++) {
            for (int j = 1; j < cols - 1; j++) {
                // Can grid[i][j] be the apex of an inverted pyramid?
                if (grid[i][j] == 1 && grid[i - 1][j] >= 1) {
                    grid[i][j] = Math.min(grid[i - 1][j - 1], grid[i - 1][j + 1]) + 1;
                    result += grid[i][j] - 1;
                }
            }
        }

        return result;
    }
    public int countPyramids(int[][] grid) {
        int result = countInvertedPyramids(grid);

        int rows = grid.length;
        int[][] reversed = new int[rows][];
        for (int i = 0; i < rows; i++) {
            reversed[i] = grid[rows - 1 - i];
        }

        result += countInvertedPyramids(reversed);

        return result;
    }
}        
    /*public int countPyramids(int[][] grid) {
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


        int m = grid.length;
        int n = grid[0].length;
        int answer = 0;
        // pass = 0: upright pyramids (moving upward from bottom row m - 1 to 0)
        // pass = 1: inverse pyramids (moving downward from top row 0 to m - 1)
        for (int pass = 0; pass < 2; pass++) {
            int[] prev = new int[n];

            for (int step = 0; step < m; step++) {
                int i = (pass == 0) ? (m - 1 - step) : step;
                int[] curr = new int[n];
                for (int j = 0; j < n; j++) {
                    // Barren land cannot anchor a fertile pyramid
                    if (grid[i][j] == 0) {
                        continue;
                    }
                    // A single fertile cell has height 1
                    curr[j] = 1;
                    // Interior columns can expand into a pyramid of height >= 2
                    if (j > 0 && j < n - 1) {
                        int minNeighbor = Math.min(prev[j - 1], Math.min(prev[j], prev[j + 1]));
                        curr[j] += minNeighbor;
                    }
                    // Add pyramids of size > 1 (heights 2..curr[j]) rooted at (i, j)
                    answer += curr[j] - 1;
                }
                // Shift current row into prev for the next row in this pass
                prev = curr;
            }
        }
        return answer;
    }*/   
