class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (set.contains(num)) {
                return true;
            }
            set.add(num);// if we had add it before checking the contains then it would have collided with one and another so first check then add them. 
        }
        return false;
    }
}