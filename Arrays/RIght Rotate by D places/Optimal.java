//Optimal approach to right shift an array by D places
//Declare a function which can reverse an array
//Step1:Reverse whole array ones
//Step2:Revese the first half(0 to d-1) and second half(d to n) individually
//Step3:Print the shifted array

import java.util.Scanner;

public class Optimal {

    //Reverse function
    static void reverse(int arr[],int start,int end){
        while(start<=end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
    static void right_Rotate_by_D(int arr[],int n,int d){
        d %= n;
        reverse(arr,0,n-1);
        reverse(arr,0,d-1);
        reverse(arr,d,n-1);
        
        //Printing array
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // array size
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt(); // input array
        }

        System.out.println("Enter number of times to right rotate array:");
        int d = sc.nextInt();

        right_Rotate_by_D(arr, n, d);
        sc.close();
    }
}
