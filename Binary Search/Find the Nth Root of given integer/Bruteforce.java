import java.util.Scanner;

class Bruteforce{

    static int find_Nth_Root(int n,int m){
        for (int i = 1; i <= m; i++) {
            if (Math.pow(i, n) == m)return i;
            else if(Math.pow(i, n) > m)break;
        }
        return - 1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the root:");
        int m = sc.nextInt();
        System.out.println("Enter the radical num:");
        int n = sc.nextInt();
        int ans = find_Nth_Root(n, m);
        System.out.println(ans);
        sc.close();
    }
}