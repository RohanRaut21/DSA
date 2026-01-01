import java.util.Scanner;

class Bruteforce {

    static int nCr(int n, int r) {
        int res = 1;
        for (int i = 0; i < r; i++) {
            res = res * (n - i);
            res = res / (i + 1);
        }
        return res;
    }

    static void print_Row(int n) {
        for (int c = 1; c <= n; c++) {
            System.out.print(nCr(n - 1, c-1) + " ");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a row to print in Pascal's Triangle:");
        int n = sc.nextInt();
        print_Row(n);
        sc.close();
    }
}
