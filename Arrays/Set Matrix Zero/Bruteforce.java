
import java.util.Scanner;

class Bruteforce{
    static int[][] setMatrixZero(int arr[][]){
        int n = arr.length;
        int m = arr[0].length;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if (arr[i][j] == 0) {
                    markRow(arr,i,m);
                    markCol(arr,j,n);
                }
            }
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if (arr[i][j] == -1) {
                    arr[i][j] = 0;
                }
            }
        }
        return arr;
    }
    static void markRow(int arr[][],int i,int m){
        for(int j=0;j<m;j++){
            if (arr[i][j] != 0 ) {
                arr[i][j] =-1;
            }
        }
    }
    static void markCol(int arr[][],int j,int n){
        for(int i=0;i<n;i++){
            if (arr[i][j] != 0 ) {
                arr[i][j] =-1;
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        int col = sc.nextInt();
        int arr[][] = new int[row][col];
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        sc.close();
        setMatrixZero(arr);

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}