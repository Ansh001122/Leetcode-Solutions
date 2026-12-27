class Solution {
    public String largestOddNumber(String num) {
        int n = num.length();
        for(int i = n-1;i >= 0;i--){
            char ch = num.charAt(i);
            if(Character.getNumericValue(ch) % 2 != 0){ //Character.getNumericValue(char ch)->Converts a character into itsnumeric int value
                return num.substring(0 , i+1);//String.substring(int beginIndex, int endIndex)
            }
        }
        return "";
    }
}