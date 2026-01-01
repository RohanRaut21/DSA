import java.util.Scanner;

public class Optimal {

    static int find_Element(int n,int r){
        if(n<r)return -1;
        int res = 1;

        for(int i=0;i<r;i++){
            res = res *(n-i);
            res = res / (i+1);
        }
        return res;
    }

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows and column for pascal's triangle:\n");
        int row = sc.nextInt();
        int col = sc.nextInt();
        int element = find_Element(row-1,col-1);
        System.out.println(element);
        sc.close();
    }
}
