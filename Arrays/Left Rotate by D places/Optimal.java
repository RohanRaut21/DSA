//Optima Approach to rotate an array leftword
//Create the reverse function
//Divide the array in two halves 
//First half in form 0 to d and Second half is form d+1 to n-1
//Reverse each half seperately and the reverse the entire array---there you go... 

import java.util.Scanner;

public class Optimal {
    static void reverse(int arr[],int start,int end){
        while (start<=end) {
            int temp =arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end --;
        }    
    }
    static void left_Rotate_by_D(int arr[],int n,int d){
        d %=n;
        reverse(arr,0,d-1);
        reverse(arr,d,n-1);
        reverse(arr,0,n-1);

        //Printing output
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
        System.out.println("Enter number of time to rotate array leftside");
        int  d = sc.nextInt();
        left_Rotate_by_D(arr,n,d);
        sc.close();  
    }
}
