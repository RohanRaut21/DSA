class Bruteforce{

    static int find_Sqrt(int n){
        int ans = 1;
        for (int i = 1; i <= n; i++) {
            if (i*i <= n) {
                ans = i;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int n = 100;
        int ans = find_Sqrt(n);
        System.out.println(ans);
    }
}