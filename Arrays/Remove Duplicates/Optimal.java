import java.util.Scanner;

public class Optimal {
    
    static void remove_Duplicates(int arr[],int n){
        if(n==0 || n==1){
            return;
        }
        int i=0;
        for(int j=1;j<n;j++){
            if (arr[j] != arr[i]) {
                i++;
                arr[i] = arr[j];
            }
        }
        for(int k=0;k<=i;k++){
            System.out.print(arr[k]+" ");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        remove_Duplicates(arr, n);
        
    }
}
