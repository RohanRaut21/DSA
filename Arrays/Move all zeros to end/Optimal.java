//Move zeros to end of an array
//Optimal Approach - Two Pointer Approach
//Pointer i == iterates through an array
//Pointer j == awlays points at the zero element in an array
//Step 1: Initialize j = -1;
//Step 2: Move j to first zero element in an array
//Step 3: Iterate thorugh an array swap non zero element with j

import java.util.Scanner;

public class Optimal {
    static void zeros_to_end(int arr[],int n){
        
        int j =-1;
        
        for(int i=0;i<n;i++){
            if (arr[i] ==0) {
                j = i;
                break;
            }
        }
        
        for(int i = j+1;i<n;i++){
            if (arr[i] != 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }

        //Printing output array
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
        zeros_to_end(arr,n);
        sc.close();
    }
}
