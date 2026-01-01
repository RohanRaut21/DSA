//Better Approach - Using Hashing
//Step1: Determine the maximun element in an array
//Declare the hash array with size of max element
//Store the frequency of elements in hash array
//Again iterate through array and return the index with frequency 1
import java.util.Scanner;
public class Better {
    static int single_Num(int arr[],int n){
        int max = arr[0];
        //Step1
        for(int i=0;i<n;i++){
            max = Math.max(max, arr[i]);
        }
        //Step2
        int hash[] = new int[max+1];

        for(int i=0;i<n;i++){
            hash[arr[i]]++;
        }

        //Step3
        for(int i=0;i<n;i++){
            if (hash[arr[i]] == 1) {
                return arr[i];
            }
        }
        return -1;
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
        sc.close();
    }
}
