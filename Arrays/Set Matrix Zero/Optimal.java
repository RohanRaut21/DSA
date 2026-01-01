import java.util.Scanner;
public class Optimal {
    
    static int[][] setMatrixZero(int arr[][]){
        //row -- arr[i][0]
        //col -- arr[0][j]
        int n = arr.length;
        int m = arr[0].length;
        int col0 = 1;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if (arr[i][j] == 0) {
                    //mark row
                    arr[i][0] = 0;

                    //mark col
                    if(j != 0){
                        arr[0][j] = 0;
                    }
                    else{
                        col0 = 0;
                    }    
                }
            }
        }

        for(int i=1;i<n;i++){
            for(int j=1;j<m;j++){
                if (arr[i][0] == 0 || arr[0][j] == 0) {
                    arr[i][j] = 0;
                }
            }
        }

        if (arr[0][0] == 0) {
            for(int j=1;j<m;j++){
                arr[0][j] =0;
            }
        }

        if (col0 == 0) {
            for(int i=0;i<n;i++){
                arr[i][0] = 0;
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
        setMatrixZero(arr);

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}
