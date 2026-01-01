public class Optimal {

    static int find_Sqrt(int n){
        int ans = 1;
        int low = 1;
        int high = n;
        while (low <= high) {
            int mid = (low + high)/2;
            if ((mid * mid) <= n) {
                ans = mid;
                low = mid + 1;
            }
            else if((mid * mid) > n){
                high = mid - 1; 
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int n = 55;
        int ans = find_Sqrt(n);
        System.out.println(ans);
    }
}
