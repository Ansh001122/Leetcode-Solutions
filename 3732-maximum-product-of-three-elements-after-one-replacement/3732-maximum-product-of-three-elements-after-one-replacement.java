class Solution {
    public long maxProduct(int[] nums) { // find the absolute largest values like num1 , num2 and at last multiply them with 100_000L.
        int max1 = Integer.MIN_VALUE;
        int secondmax2 = Integer.MIN_VALUE;
        for(int i = 0;i < nums.length;i++){
            int abs = Math.abs(nums[i]);
            if(abs > max1){
                secondmax2 = max1;
                max1 = abs;
            }
            else if(abs > secondmax2){
                secondmax2 = abs;
            }
        }
        return 1L * max1 * secondmax2 * 100_000L;

    }
}