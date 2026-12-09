class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
       int n = s.length();
        int m = sub.length();
        if (m > n) {
            return false;
        }

        boolean[][] canTransform = new boolean[128][128];
        for (int c = 0; c < 128; c++) {
            canTransform[c][c] = true;
        }
        for (char[] map : mappings) {
            canTransform[map[0]][map[1]] = true;
        }

        for (int i = 0; i <= n - m; i++) {
            boolean matched = true;
            for (int j = 0; j < m; j++) {
                char fromSub = sub.charAt(j);
                char targetS = s.charAt(i + j);
                if (!canTransform[fromSub][targetS]) {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                return true;
            }
        }

        return false; 
    }
}