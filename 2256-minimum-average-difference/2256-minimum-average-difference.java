class Solution {
    public int minimumAverageDifference(int[] nums) {
        /*int n = nums.length;//1st way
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
        return bestIndex;

        //2nd way.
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
        return ans;*/

        //written by copying c++
        int n = nums.length;
        long sum = 0L;
        for (int num : nums) {
            sum += num;
        }
        long LS = 0;
        long RS = 0;
        long res = Long.MAX_VALUE;
        int idx = -1;

        for(int i = 0;i<n;i++){
            LS += nums[i];
            RS = sum - LS;

            int n1 = i+1;
            int n2 = n-n1;//whole = n and n1 is left so whole - left gives right.

            long leftavg = LS/n1;
            long rightavg = (i == n - 1) ? 0 : RS/n2;
            long diff = Math.abs(leftavg - rightavg);

            if(res > diff){
                res = diff;//if my current res is bigger than the diff so we change the current res by diff and update the idx.
                idx = i;
            }
        }
        return idx;
    }
}