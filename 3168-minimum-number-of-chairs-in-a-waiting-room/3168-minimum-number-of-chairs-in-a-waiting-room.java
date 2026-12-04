class Solution {
    public int minimumChairs(String s) {
       int current = 0, max = 0;
       for(int i = 0;i < s.length();i++){
        char c = s.charAt(i);
            if (c == 'E') {
                current++;
                max = Math.max(max, current);
            } else if (c == 'L') {
                current--;
            }
        }
        return max;  
    }
}