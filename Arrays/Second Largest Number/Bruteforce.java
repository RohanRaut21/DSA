//Largest element in an array
import java.util.*;
import java.util.Arrays;
class Bruteforce{

    static int second_largest(int arr[],int n){
        Arrays.sort(arr);
        int largest = arr[n-1];
        int second_largest = 0;
        for(int i=n-2;i>=1;i--){
            if(arr[i] != largest){
                second_largest = arr[i];
                break;
            }
        }
        return second_largest;
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int second_largest = second_largest(arr,n);
        System.out.println(second_largest);
    }
}