class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int num : nums) {
            seen.add(num);
        }
        for(int num : nums){
            int reverse = reversedigit(num);
            if(!seen.contains(reverse)){
                return num;
            }
        }
        return -1;
    }
    private int reversedigit(int num){
        int rev = 0;
        while(num > 0){
            rev = rev * 10 + (num % 10);
            num /= 10;
        }
        return rev;
    }
}