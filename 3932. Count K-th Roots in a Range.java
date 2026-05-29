class Solution {
    public int countKthRoots(int l, int r, int k) {
        //use (l)^(1/k) <= x <= (r)^(1/k)
        //Formula = right - left + 1
        int left = KthRootCeil(l , k);
        int right = KthRootFloor(r , k);

        if (left > right) return 0;
        return (int) (right - left + 1);
    }
    public static int KthRootCeil(int n , int k){
        int ans = 0;
        int low = 0 , high = n ;
        while (low <= high){
            int mid = (low + high)/2;

            if (power(mid , k , n) >= n){
                ans = mid;
                high = mid - 1; //Find more smaller value
            }else{
                low = mid + 1;
            }
        }
        return ans; //Here, ans -> Smallest Possible value
    }
    public static int KthRootFloor(int n , int k){
        int ans = 0;
        int low = 0 , high = n ;
        while (low <= high){
            int mid = (low + high)/2;

            if (power(mid , k , n) <= n){
                ans = mid;
                low = mid + 1; //Find more larger value
            }else{
                high = mid - 1;
            }
        }
        return ans;//Here, ans -> Largest Possible value
    }
    public static long power(int x , int k , int limit){
        long result = 1; //To avoid overflow
        for (int i = 0 ; i < k ; i++){
            result *= x;
            if (result > limit) {
                return result;
            }
        }
        return result;
    }
}
