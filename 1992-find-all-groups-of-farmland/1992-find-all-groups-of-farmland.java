class Solution {
    /*int m;
    int n;
    List<int[]> result;
    int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

    void dfs(int[][] land, int i, int j, int[] r2, int[] c2) {
        land[i][j] = 0;

        r2[0] = Math.max(r2[0], i);
        c2[0] = Math.max(c2[0], j);

        for (int[] dir : directions) {
            int i_ = i + dir[0];
            int j_ = j + dir[1];

            if (i_ >= 0 && i_ < m && j_ >= 0 && j_ < n && land[i_][j_] == 1) {
                dfs(land, i_, j_, r2, c2);
            }
        }
    }
    public int[][] findFarmland(int[][] land) {
        m = land.length;
        n = land[0].length;
        result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1) {
                    int r1 = i;
                    int c1 = j;
                    int[] r2 = {-1};
                    int[] c2 = {-1};

                    dfs(land, i, j, r2, c2);
                    result.add(new int[]{r1, c1, r2[0], c2[0]});
                }
            }
        }
        return result.toArray(new int[result.size()][]);
    }*/


     private int[] extractFarmlandGroup(int[][] land, int row, int col) {
        int mr = row;
        int mc = col;

        for (int i = row; i < land.length; i++) {
            if (land[i][col] != 1) {
                break;
            }
            mr = i;
        }
        for (int j = col; j < land[0].length; j++) {
            if (land[row][j] != 1) {
                break;
            }
            mc = j;
        }
        for (int i = row; i <= mr; i++) {
            for (int j = col; j <= mc; j++) {
                land[i][j] = 0;
            }
        }
        return new int[]{row, col, mr, mc};
    }
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> ans = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1) {
                    int[] temp = extractFarmlandGroup(land, i, j);
                    ans.add(temp);
                }
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }    
}