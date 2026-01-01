import java.util.Scanner;

public class Better {

    static int[][] setMatrixZero(int arr[][]){
        int n = arr.length;
        int m = arr[0].length;
        int rowArray[] = new int[n];
        int colArray[] = new int[m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if (arr[i][j] ==0) {
                    rowArray[i] = 1;
                    colArray[j] = 1;
                }
            }
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if ((rowArray[i] ==1 )|| (colArray[j] == 1)){
                    arr[i][j] = 0;
                }
            }
        }
        return arr;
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
