class Solution {
    public long appealSum(String s) {
        // we will use the concept of start and end (so -> (i+1) * (n-i)(start * end))
        //now as we had gone far so we are also counting duplicates so for that new fromula will be -> ((i-Last[Seen[i]]) * (n-i)).
        //(**Contribution of a character in how many substrings**)

        int n = s.length();
        int[] last = new int[26];
        Arrays.fill(last, -1);

        long result = 0;
        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';

            long leftStart = i - last[ch]; //Start
            long rightEnd = n - i; //End
            result += leftStart * rightEnd;
            last[ch] = i;// update the current that it has been seen.
        }
        return result;
        

        
        
    }
}