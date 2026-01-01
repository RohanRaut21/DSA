
import java.util.Scanner;

//Generate each row at a time

public class Optimal {

    static void print_Row(int n){
        int res = 1;
        System.out.print(res+" ");
        for(int i = 1;i<n;i++){
            res = res*(n-i)/i;
            
            System.out.print(res+" ");
        }
    }
    static void print_Triangle(int n){
        for(int i=1;i<=n;i++){
            print_Row(i);
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        print_Triangle(n);
    }    
}
