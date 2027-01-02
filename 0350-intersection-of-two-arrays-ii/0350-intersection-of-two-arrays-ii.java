class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        /*Map<Integer,Integer> map = new HashMap<>();
        for(int num : nums1){
            map.put(num , map.getOrDefault(num , 0) + 1); // for frequency
        }
        List<Integer> list = new ArrayList<>();
        for(int num : nums2){
              if (map.getOrDefault(num, 0) > 0) {
                list.add(num);
                map.put(num, map.get(num) - 1);
            }
        }
        int[] intersection = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            intersection[i] = list.get(i);
        }
        return intersection;*/ // this whole intersection equals to -> return list.stream().mapToInt(Integer::intValue).toArray();

        //# approach 2 -> Sorted Two-Pointer

        Arrays.sort(nums1);
        Arrays.sort(nums2);

        List<Integer> result = new ArrayList<>();
        int i = 0;
        int j = 0;

        while (i < nums1.length && j < nums2.length) {
            if (nums1[i] < nums2[j]) {
                i++;
            } else if (nums1[i] > nums2[j]) {
                j++;
            } else {
                result.add(nums1[i]);
                i++;
                j++;
            }
        }
        int[] intersection = new int[result.size()];
        for (int idx = 0; idx < result.size(); idx++) {
            intersection[idx] = result.get(idx);
        }
        return intersection;
    }
}