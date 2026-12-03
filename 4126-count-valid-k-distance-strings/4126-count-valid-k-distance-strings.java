class Solution {
    private static final int MOD = 1_000_000_007;

    public int countValidStrings(int n, int k) {
        long res = 1;
        for (int i = 0; i < n; i++) {
            res = (res * (i >= k ? 25 : 26)) % MOD; //Quick Trace (n = 4, k = 2, MOD = 1_000_000_007) Start: res = 1 ->i = 0 (0 < 2): res = (1 * 26) % MOD = 26 ->i = 1 (1 < 2): res = (26 * 26) % MOD = 676 ->i = 2 (2 >= 2): res = (676 * 25) % MOD = 16900 ->i = 3 (3 >= 2): res = (16900 * 25) % MOD = 422500 (Little demo of tenary operator)
        }
        return (int) res; // O(n) this is good but we can do a little better
    }
}

/*class Solution {  // O(logn)
    private static final long MOD = 1_000_000_007L;

    private long power(long base, long exp) {
        long ans = 1L;
        base %= MOD;
        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                ans = (ans * base) % MOD;
            }
            base = (base * base) % MOD;
            exp >>= 1;
        }
        return ans;
    }
    public int countValidStrings(int n, int k) {
        int freePositions = Math.min(n, k);
        int constrainedPositions = Math.max(0, n - k);

        long first = power(26L, freePositions);
        long second = power(25L, constrainedPositions);

        return (int) ((first * second) % MOD);
    }
}*/