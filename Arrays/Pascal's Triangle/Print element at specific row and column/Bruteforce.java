import java.util.Scanner;

class Bruteforce{

    static int  factorial(int n){
        
        if(n==1)return 1;
        return n * factorial(n-1);
    }
    static int find_Element(int row,int col){
        if(col>row)return -1;
        int numerator = factorial(row-1);
        int denominator = factorial(col-1)*factorial(row-col);
        return numerator/denominator;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows and column for pascal's triangle:\n");
        int row = sc.nextInt();
        int col = sc.nextInt();
        int element = find_Element(row,col);
        System.out.println(element);
        sc.close();
    }
}