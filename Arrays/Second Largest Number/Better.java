//Better Approach
//1.Find largest
// 2.Initialize second_largest = -1;
// 3.if arr[i] > second_largest && not equal to largest
// 4.then second_largest = arr[i]

import java.util.Scanner;

class Better{

    static int second_largest(int arr[],int n){
        int largest = arr[0];
        int second_largest = -1;
        for(int i=0;i<n;i++){
            if (arr[i]>largest) {
                largest = arr[i];
            }
        }
        for(int i=0;i<n;i++){
            if (arr[i]>second_largest  && arr[i] != largest) {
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
