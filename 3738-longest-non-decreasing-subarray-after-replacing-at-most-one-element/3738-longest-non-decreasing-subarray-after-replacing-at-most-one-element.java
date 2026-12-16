class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int prevlen = 0; // to store length of the traversed subarray
        int i = 0; // this pointer will move in the array
        int res = 1;
        while(i < n){
            int j = i;
            while(j+1 < n && nums[j] <= nums[j+1]){
                j++;
            }    
            int len = j-i+1;//length of current subarray
            res = Math.max(res,Math.min(len+1,n));
        
            if(i >= 2){ //i >= 2 because we are going i-2 so for exception we do this.
                boolean changeleft = (nums[i-2] <= nums[i]);
                boolean changecurr = (i+1 < n) && (nums[i-1] <= nums[i+1]);

                if(changeleft || changecurr){
                    res = Math.max(res,prevlen + len);
                }
            }
            prevlen = len;//after moving 2 subarrays and now on 3rd so we put the second as prev and iterate on 3rd
            i = j+1;
        }
        return res;

    }
}