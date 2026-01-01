//Find the number that appears once while other are appearing twice
//Optimal Solution
//xor every element in an array the solution will be the single element
import java.util.Scanner;
class Optimal{
    static int single_Num(int arr[],int n){
        int xor = 0;
        for(int i=0;i<n;i++){
            xor ^=arr[i];
        }
        return xor;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int ans = single_Num(arr,n);
        System.out.println(ans);
    }
}