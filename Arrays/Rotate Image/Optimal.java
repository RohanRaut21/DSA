//This approach consist of two steps 
//1.Transpose
//2.Reverse Rows

import java.util.Scanner;

public class Optimal {
    static int[][] rotateImage(int arr[][]){
        int n = arr.length;
        int m = arr[0].length;

        //Transpose the matrix
        for(int i =0;i<=n-2;i++){
            for(int j=i+1;j<m;j++){
                int temp =arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
        //Reverse rows
        for(int i=0;i<n;i++){
            for(int j=0;j<n/2;j++){
                int temp = arr[i][j];
                arr[i][j] = arr[i][n-j-1];
                arr[i][n-j-1] = temp;
            }
        }    
        return arr;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        int col = sc.nextInt();
        int arr[][] = new int[row][col];
        int n = arr.length;
        int m = arr[0].length;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr[i][j] = sc.nextInt();
            }  
        }
        int ans[][] = rotateImage(arr);
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(ans[i][j] + " ");
            }  
            System.out.println();
        }
        sc.close();
    }
}
