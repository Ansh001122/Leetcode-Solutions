class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        Map<Integer,Integer> map = new HashMap<>();

        for(int i = 0;i < n;i++){
            map.put(nums[i],i); //stored each number with its index in map STEP:1
        }
        for(int[] operation : operations){ //process all operations STEP:2
            int oldvalue = operation[0];
            int newvalue = operation[1];
            int idx = map.get(oldvalue); // find the index of old value STEP:3

            nums[idx] = newvalue; //update the array STEP:4

            map.remove(oldvalue); // update the HashMap STEP:5
            map.put(newvalue,idx);
        }
        return nums;
    }
}