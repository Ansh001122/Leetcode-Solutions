class Solution {
    public boolean canBeIncreasing(int[] nums) {
        int removed = 0;
        int prev = nums[0];

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > prev) {
                prev = nums[i];
            } else {
                removed++;
                if (removed > 1) {
                    return false;
                }
                // Remove nums[i - 1] instead of nums[i] if that keeps it strictly increasing
                if (i == 1 || nums[i] > nums[i - 2]) {
                    prev = nums[i];
                }
                // Otherwise, drop nums[i] and keep `prev` unchanged
            }
        }
        return true;
    }
}