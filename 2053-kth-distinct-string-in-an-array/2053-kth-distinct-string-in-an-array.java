class Solution {
    public String kthDistinct(String[] arr, int k) {
       Map<String, Integer> map = new HashMap<>();
       for(String s : arr){
        map.put(s , map.getOrDefault(s,0)+1);
       }
       for(String s : arr){
        if(map.get(s) == 1){ // now from frequency we will check distinct one
            k--; // and decrease the k value 
            if(k == 0){ // when value of k == 0 then we will return that particular distinct string
                return s;
            }
        }
       }
       return "";

    }
}