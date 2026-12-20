class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder check = new StringBuilder(); // Brute-force Approach..

        for (String word : words) {
            check.append(word);
            if (check.toString().equals(s)){ // this line is most important because it's checking after concat  
                return true;
            }    
        }
        return false; 
    }
}