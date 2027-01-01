/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) { //we will use basic binary search 1 <= bad <= n <= 231 - 1 as we have tihs constraints so from this we got the idea of mid = l + (r - l) / 2 other wise we would use the common one l+r/2 .

        int l = 1;
        int r = n,res = -1;
        while(l <= r){
            int mid = l + (r - l) / 2;
            if(isBadVersion(mid)){
                res = mid;
                r = mid - 1;
            }
            else{
                l = mid + 1;
            }
        }
        return res;
    }
}