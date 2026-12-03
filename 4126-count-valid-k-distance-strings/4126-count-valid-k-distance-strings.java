class Solution {
    private static final int MOD = 1_000_000_007;

    public int countValidStrings(int n, int k) {
        long res = 1;
        for (int i = 0; i < n; i++) {
            res = (res * (i >= k ? 25 : 26)) % MOD;
        }
        return (int) res;
    }
}