class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] bulbOn = new boolean[101];
        for(int bulb : bulbs){
            bulbOn[bulb] = !bulbOn[bulb];
        }
        List<Integer> res = new ArrayList<>();
        for(int i = 0;i <= 100;i++){
            if(bulbOn[i]){
                res.add(i);
            }
        }
        return res;
    }
}