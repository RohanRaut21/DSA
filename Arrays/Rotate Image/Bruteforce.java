
import java.util.Scanner;

class Bruteforce{
    
    static int[][] rotateImage(int arr[][]){
        int n = arr.length;
        int m = arr[0].length;
        int ans[][] = new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                ans[i][j] = arr[n-j-1][i];
            }
        }
        return ans;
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
                System.out.print(ans[i][j] + "  ");
            }  
            System.out.println();
        }
        sc.close();
    }
}