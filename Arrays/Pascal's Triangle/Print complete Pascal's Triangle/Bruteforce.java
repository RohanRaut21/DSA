
import java.util.Scanner;

//Generate each element individually using nCr

class Bruteforce{

    static int find_Element(int n,int r){
        if(n<r)return -1;
        int res = 1;

        for(int i=0;i<r;i++){
            res = res *(n-i);
            res = res / (i+1);
        }
        return res;
    }

    static void print_Triangle(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print(find_Element(i, j) +" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();
        print_Triangle(n);
    }
}