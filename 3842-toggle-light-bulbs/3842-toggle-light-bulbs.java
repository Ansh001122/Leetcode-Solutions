class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        /*boolean[] bulbOn = new boolean[101];
        for(int bulb : bulbs){
            bulbOn[bulb] = !bulbOn[bulb];
        }
        List<Integer> res = new ArrayList<>();
        for(int i = 0;i <= 100;i++){
            if(bulbOn[i]){
                res.add(i);
            }
        }
        return res;*/


        //XOR Version
        int[] bulbOn = new int[101]; // 0 = OFF, 1 = ON
        for (int bulb : bulbs) {
            bulbOn[bulb] ^= 1;
        }
        List<Integer> res = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (bulbOn[i] == 1) {
                res.add(i);
            }
        }
        return res;
    }
}