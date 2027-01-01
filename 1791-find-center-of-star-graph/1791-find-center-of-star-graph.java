class Solution {
    public int findCenter(int[][] edges) {
        int []first = edges[0];//{a,b}
        int []second = edges[1];//{c,a}

        if(first[0] == second[0] || first[0] == second[1]){
            return first[0]; //If first[0] matches either endpoint of second, then first[0] must be the center.
        }
        return first[1];//Otherwise, first[0] isn't in second, so the shared node must be first[1].
    }
}