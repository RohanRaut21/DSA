import java.util.Scanner;

public class Optimal {
    static int second_largest(int arr[],int n){
        int largest = arr[0];
        int second_largest = -1;
        
        for(int i=1;i<n;i++){
            if (arr[i]>largest) {
                second_largest = largest;
                largest = arr[i];
            }
            else if(arr[i]<largest && arr[i]>second_largest){
                second_largest = arr[i];
            }
        }
        return second_largest;
    }
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int second_largest = second_largest(arr,n);
        System.out.println(second_largest);
        sc.close();
    }
}
