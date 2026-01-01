import java.util.Scanner;

public class Optimal {

    static void print_Row(int n){
        int res = 1;
        System.out.print(res+" ");
        for(int i = 1;i<n;i++){
            res = res*(n-i)/i;
            
            System.out.print(res+" ");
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
