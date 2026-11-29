class Solution {
    public int[] searchRange(int[] nums, int target) {
        int left = findleft(nums, target);
        int right = findright(nums, target);

        return new int[] {left,right}; 
    }
    private int findleft(int[] nums, int target){
        int idx = -1, low = 0, high = nums.length - 1;

        while(low <= high){
            int mid = low + (high - low) / 2;
            if(target == nums[mid]){
                idx = mid;
                high = mid - 1; // look in the left sub array
            }
            else if(nums[mid] < target){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return idx;
    }
    private int findright(int[] nums, int target){
        int idx = -1, low = 0, high = nums.length - 1;

        while(low <= high){
            int mid = low + (high - low) / 2;
            if(target == nums[mid]){
                idx = mid;
                low = mid + 1;// look in the right sub array
            }
            else if(nums[mid] < target){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return idx;
    }    
}