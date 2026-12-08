class Solution {
    public int minimumAverageDifference(int[] nums) {
        /*int n = nums.length;
        long totalSum = 0L;
        for (int num : nums) {
            totalSum += num;
        }
        long leftSum = 0L;
        long minDiff = Long.MAX_VALUE;
        int bestIndex = 0;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            long leftAvg = leftSum / (i + 1);
            int rightCount = n - i - 1;
            long rightAvg = (rightCount == 0) ? 0L : (totalSum - leftSum) / rightCount;
            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < minDiff) {
                minDiff = diff;
                bestIndex = i;
            }
        }
        return bestIndex;*/

        long total = 0L;
        long left = 0L;
        long min = Long.MAX_VALUE;
        int ans = 0;

        for (int x : nums) {
            total += x;
        }
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            left += nums[i];
            long right = total - left;
            long a = left / (i + 1);
            long b = (i == n - 1) ? 0L : right / (n - i - 1);
            long diff = Math.abs(a - b);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }
        return ans;
    }
}