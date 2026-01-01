
import java.util.Scanner;

public class Optimal {
    static void left_Rotate_by_One(int arr[],int n){
        int temp = arr[0];
        for(int i=1;i<n;i++){
            arr[i-1] = arr[i];
        }
        arr[n-1] = temp;
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        left_Rotate_by_One(arr,n);
        sc.close();
    }
}
