class Solution {
    public int countDominantElements(int[] nums) {
        /*int n = nums.length;
        if(n == 1){
            return 1;
        }
        int count = 0;
        if (nums[0] >= nums[1]) {
            count++;
        }
        if (nums[n - 1] >= nums[n - 2]) {
            count++;
        }
        for (int i = 1; i < n - 1; i++) {
            long neighborSum = (long) nums[i - 1] + nums[i + 1];
            if (2L * nums[i] >= neighborSum) {
                count++;
            }
        }
        return count;*/


        int n = nums.length;
        int count = 0;

        for (int i = 0; i < n; i++) {
            long sum = 0L;
            int neighbors = 0;

            if (i > 0) {
                sum += nums[i - 1];
                neighbors++;
            }
            if (i + 1 < n) {
                sum += nums[i + 1];
                neighbors++;
            }
            if (neighbors == 0 || (long) nums[i] * neighbors >= sum) {
                count++;
            }
        }
        return count;
    }
}